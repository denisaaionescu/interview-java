package com.inginerie.software.servlets.student;

import com.inginerie.software.common.student.StudentListViewDto;
import com.inginerie.software.ejb.StudentBean;
import jakarta.annotation.security.DeclareRoles;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.HttpConstraint;
import jakarta.servlet.annotation.HttpMethodConstraint;
import jakarta.servlet.annotation.ServletSecurity;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.logging.Logger;
@DeclareRoles({"STUDENT", "ADMIN","COMPANY_REPRESENTATIVE","DEPARTMENT_REPRESENTATIVE"})
@ServletSecurity(value = @HttpConstraint(rolesAllowed = {"STUDENT", "ADMIN","COMPANY_REPRESENTATIVE","DEPARTMENT_REPRESENTATIVE"}),
        httpMethodConstraints = {@HttpMethodConstraint(value = "POST", rolesAllowed = {"DEPARTMENT_REPRESENTATIVE","ADMIN"})})
@WebServlet(name = "ViewStudents", value = "/ViewStudents")
public class ViewStudents extends HttpServlet {

    @Inject
    StudentBean studentBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String page = request.getParameter("page");
        String searchValue = request.getParameter("searchValue");
        String internshipStatus = request.getParameter("internshipStatus");

        try {
            int currentPage = (page != null && !page.isEmpty()) ? Integer.parseInt(page) : 1;

            String userEmail = request.getUserPrincipal().getName();
            StudentListViewDto studentListView = studentBean.getStudentListView(currentPage, searchValue, internshipStatus, userEmail);

            request.setAttribute("studentListView", studentListView);
            request.getRequestDispatcher("/WEB-INF/pages/students.jsp").forward(request, response);

        } catch (Exception e) {
            request.getSession().setAttribute("message", "Error: " + e.getMessage());
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("deleteAll".equals(action)) {
            boolean isAuthorized = request.isUserInRole("DEPARTMENT_REPRESENTATIVE") || request.isUserInRole("ADMIN");

            if (isAuthorized) {
                try {
                    studentBean.deleteAllStudents();
                    request.getSession().setAttribute("message", "INFO: All students have been deleted successfully.");
                } catch (Exception e) {
                    request.getSession().setAttribute("message", "ERROR: Error deleting students: " + e.getMessage());
                }
            } else {
                request.getSession().setAttribute("message", "ERROR: Unauthorized action! Only Department Representatives or Admins can perform this.");
            }
        }

        response.sendRedirect(request.getContextPath() + "/ViewStudents?page=1");

    }
}
