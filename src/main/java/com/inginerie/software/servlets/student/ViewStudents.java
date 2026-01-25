package com.inginerie.software.servlets.student;

import com.inginerie.software.common.student.StudentListViewDto;
import com.inginerie.software.ejb.StudentBean;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.logging.Logger;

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

    }
}
