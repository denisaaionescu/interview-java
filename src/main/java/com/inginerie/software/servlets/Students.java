package com.inginerie.software.servlets;

import com.inginerie.software.common.PositionDetailsDto;
import com.inginerie.software.common.StudentDetailsDto;
import com.inginerie.software.ejb.StudentBean;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "Students", value = "/Students")
public class Students extends HttpServlet {

    private static final int PAGE_SIZE = 10;
    private static final int DEFAULT_PAGE = 1;
    private static final int MIN_PAGE = 1;

    @Inject
    StudentBean studentBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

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
        request.setAttribute("totalPages", totalPages);
        request.setAttribute("currentPage", currentPage);
        request.setAttribute("studentCount", studentCount);

//        TODO: function shall return the department positions
        List<PositionDetailsDto> internships = new ArrayList<>();
        internships.add(new PositionDetailsDto(1L, "Software Developer Intern", "Tech Solutions", null, null));
        internships.add(new PositionDetailsDto(2L, "Web Developer Intern", "Web Innovators", null, null));

        request.setAttribute("internships", internships);
        request.setAttribute("students", students);

            request.getRequestDispatcher("/WEB-INF/pages/students.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
//        TODO: delete or assign to internship selected students
//        retrieve action from request (delete or assign)
//        String action = request.getParameter("action");
        response.sendRedirect(request.getContextPath() + "/Students");
    }
}
