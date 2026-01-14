package com.inginerie.software.servlets;

import com.inginerie.software.common.PositionDetailsDto;
import com.inginerie.software.common.Status;
import com.inginerie.software.common.StudentDetailsDto;
import com.inginerie.software.ejb.ApplicationBean;
import com.inginerie.software.ejb.PositionBean;
import com.inginerie.software.ejb.StudentBean;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.Date;
import java.util.List;
import java.util.logging.Logger;

@WebServlet(name = "Students", value = "/Students")
public class Students extends HttpServlet {

    private static final Logger LOG = Logger.getLogger(Students.class.getName());
    private static final int PAGE_SIZE = 10;
    private static final int DEFAULT_PAGE = 1;
    private static final int MIN_PAGE = 1;

    @Inject
    StudentBean studentBean;

    @Inject
    PositionBean positionBean;

    @Inject
    ApplicationBean applicationBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Prevent caching to ensure fresh data after delete/assign operations
        response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        response.setHeader("Pragma", "no-cache");
        response.setDateHeader("Expires", 0);

        HttpSession session = request.getSession(false);
        if (session != null) {
            String outcome = (String) session.getAttribute("outcome");
            if (outcome != null) {
                request.setAttribute("outcome", outcome);
                session.removeAttribute("outcome");
            }
            String error = (String) session.getAttribute("error");
            if (error != null) {
                request.setAttribute("error", error);
                session.removeAttribute("error");
            }

            int pageSize = PAGE_SIZE;
            int currentPage = DEFAULT_PAGE;

            String pageParam = request.getParameter("page");
            if (pageParam != null && !pageParam.isEmpty()) {
                try {
                    currentPage = Integer.parseInt(pageParam);
                    if (currentPage < MIN_PAGE) {
                        currentPage = DEFAULT_PAGE;
                    }
                } catch (NumberFormatException e) {
                    currentPage = DEFAULT_PAGE;
                }
            }

            long studentCount = studentBean.countAllStudents();
            int totalPages = (int) Math.ceil((double) studentCount / pageSize);

            if (currentPage > totalPages && totalPages > 0) {
                currentPage = totalPages;
            }

            List<StudentDetailsDto> students = studentBean.findAllStudentsDetailsPaginated(currentPage, pageSize);

            request.setAttribute("totalPages", totalPages);
            request.setAttribute("currentPage", currentPage);
            request.setAttribute("studentCount", studentCount);
            request.setAttribute("students", students);

            // Get in-faculty positions (department positions)
            List<PositionDetailsDto> internships = positionBean.findAllInFacultyPositions();
            request.setAttribute("internships", internships);

            request.getRequestDispatcher("/WEB-INF/pages/students.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        String action = request.getParameter("action");

        try {
            if ("delete".equals(action)) {
                // Delete selected students
                String[] studentIds = request.getParameterValues("studentIds");
                LOG.info("Delete action triggered. Student IDs: " + (studentIds != null ? String.join(", ", studentIds) : "none"));

                if (studentIds != null && studentIds.length > 0) {
                    int deletedCount = 0;
                    for (String studentIdStr : studentIds) {
                        try {
                            Long studentId = Long.parseLong(studentIdStr);
                            LOG.info("Attempting to delete student ID: " + studentId);
                            studentBean.deleteStudent(studentId);
                            deletedCount++;
                            LOG.info("Successfully deleted student ID: " + studentId);
                        } catch (NumberFormatException e) {
                            LOG.warning("Invalid student ID format: " + studentIdStr);
                        } catch (Exception e) {
                            LOG.severe("Failed to delete student " + studentIdStr + ": " + e.getMessage());
                            e.printStackTrace();
                        }
                    }

                    if (deletedCount > 0) {
                        session.setAttribute("outcome", deletedCount + " student(s) deleted successfully.");
                    } else {
                        session.setAttribute("error", "No students were deleted due to errors.");
                    }
                } else {
                    session.setAttribute("error", "No students selected for deletion.");
                }

            } else if ("assign".equals(action)) {
                // Assign selected students to an internship
                String[] studentIds = request.getParameterValues("studentIds");
                String positionIdStr = request.getParameter("positionId");

                if (studentIds != null && studentIds.length > 0 && positionIdStr != null && !positionIdStr.isEmpty()) {
                    try {
                        Long positionId = Long.parseLong(positionIdStr);
                        int assignedCount = 0;

                        for (String studentIdStr : studentIds) {
                            try {
                                Long studentId = Long.parseLong(studentIdStr);
                                // Create application with APPROVED status for in-faculty positions
                                applicationBean.createApplication(
                                        positionId,
                                        studentId,
                                        null,
                                        null,
                                        Status.APPROVED,
                                        new Date(),
                                        null
                                );
                                assignedCount++;
                            } catch (NumberFormatException e) {
                                LOG.warning("Invalid student ID: " + studentIdStr);
                            } catch (Exception e) {
                                LOG.warning("Failed to assign student " + studentIdStr + ": " + e.getMessage());
                            }
                        }

                        if (assignedCount > 0) {
                            session.setAttribute("outcome", assignedCount + " student(s) assigned to internship successfully.");
                        } else {
                            session.setAttribute("error", "No students were assigned.");
                        }
                    } catch (NumberFormatException e) {
                        session.setAttribute("error", "Invalid position ID.");
                    }
                } else {
                    session.setAttribute("error", "No students or position selected for assignment.");
                }

            } else {
                session.setAttribute("error", "Unknown action: " + action);
            }

        } catch (Exception ex) {
            LOG.severe("Error in doPost: " + ex.getMessage());
            session.setAttribute("error", "An error occurred: " + ex.getMessage());
        }

        response.sendRedirect(request.getContextPath() + "/Students");
    }
}
