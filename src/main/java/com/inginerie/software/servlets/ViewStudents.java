package com.inginerie.software.servlets;

import com.inginerie.software.common.company.CompanyListViewDto;
import com.inginerie.software.common.position.PositionTableDto;
import com.inginerie.software.common.Status;
import com.inginerie.software.common.student.StudentListViewDto;
import com.inginerie.software.common.student.StudentTableDto;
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

@WebServlet(name = "ViewStudents", value = "/ViewStudents")
public class ViewStudents extends HttpServlet {

    private static final Logger LOG = Logger.getLogger(ViewStudents.class.getName());
    private static final int STUDENTS_ON_PAGE = 10;
    private static final int FIRST_PAGE = 1;

    @Inject
    StudentBean studentBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String page = request.getParameter("page");
        int currentPage;
        try {
            currentPage = Integer.parseInt(page);

        StudentListViewDto studentListView = studentBean.getStudentListView(FIRST_PAGE, STUDENTS_ON_PAGE, currentPage);

            request.setAttribute("studentListView", studentListView);
            request.getRequestDispatcher("/WEB-INF/pages/students.jsp").forward(request, response);

        } catch (NumberFormatException e) {
            request.setAttribute("error", "Invalid page number. Showing first page.");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    }
}
