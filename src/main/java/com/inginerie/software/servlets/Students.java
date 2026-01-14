package com.inginerie.software.servlets;

import com.inginerie.software.common.StudentDetailsDto;
import com.inginerie.software.ejb.StudentBean;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "Students", value = "/Students")
public class Students extends HttpServlet {

    @Inject
    StudentBean studentBean;

    @Override
    protected void doGet(HttpServletRequest request,  HttpServletResponse response)
        throws ServletException, IOException {

        int pageSize = 10;
        int currentPage = 1;

        String pageParam = request.getParameter("page");
        if (pageParam != null && !pageParam.isEmpty()) {
            try {
                currentPage = Integer.parseInt(pageParam);
                if (currentPage < 1) {
                    currentPage = 1;
                }
            } catch (NumberFormatException e) {
                currentPage = 1;
            }
        }

        long totalCount = studentBean.countAllStudents();
        int totalPages = (int) Math.ceil((double) totalCount / pageSize);

        if (currentPage > totalPages && totalPages > 0) {
            currentPage = totalPages;
        }

        List<StudentDetailsDto> students = studentBean.findAllStudentsDetailsPaginated(currentPage, pageSize);

        request.setAttribute("totalPages", totalPages);
        request.setAttribute("currentPage", currentPage);
        request.setAttribute("totalCount", totalCount);
        request.setAttribute("students", students);

        request.getRequestDispatcher("/WEB-INF/pages/students.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {}
}
