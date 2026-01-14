package com.inginerie.software.servlets;

import com.inginerie.software.common.PositionDetailsDto;
import com.inginerie.software.common.StudentDetailsDto;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "Students", value = "/Students")
public class Students extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request,  HttpServletResponse response)
        throws ServletException, IOException {
//        TODO
//        This function should return a list of all students with their details
//        List<StudentDetailsDto> students = StudentBean.getAllStudentsDetails();

//        MOCK DATA
        List<StudentDetailsDto> students = new ArrayList<>();

        students.add(new StudentDetailsDto(1L, "John", "Doe", "john.doe@student.ulbsibiu.ro", "Computer Science", true, "Hello, I am John Doe, a Computer Science student at ULBS Sibiu. I am passionate about software development and AI."));
        students.add(new StudentDetailsDto(2L, "Jane", "Smith", "jane.smith@student.ulbsibiu.ro", "Software Engineering", false, "Hi, I'm Jane Smith, studying Software Engineering at ULBS Sibiu. I love coding and contributing to open-source projects."));
        students.add(new StudentDetailsDto(3L, "Alexandru", "Popescu", "alex.popescu@student.ulbsibiu.ro", "Computer Science", true, "Salut! Sunt Alexandru Popescu, student la Informatică în cadrul ULBS Sibiu. Sunt pasionat de dezvoltarea de aplicații web și mobile."));
        students.add(new StudentDetailsDto(4L, "Maria", "Ionescu", "maria.ionescu@student.ulbsibiu.ro", "Information Technology", false, "Bună! Mă numesc Maria Ionescu și studiez Tehnologia Informației la ULBS Sibiu. Îmi place să explorez noile tehnologii și să lucrez la proiecte inovatoare."));
        students.add(new StudentDetailsDto(5L, "Andrei", "Vasilescu", "andrei.vasilescu@student.ulbsibiu.ro", "Software Engineering", true, "Salut! Sunt Andrei Vasilescu, student la Ingineria Software în cadrul ULBS Sibiu. Sunt pasionat de inteligența artificială și dezvoltarea de software de înaltă calitate."));

//        TODO: set pagination attributes, students list should be paginated
//        int totalCount = 45; // Total number of students
//        int pageSize = 10; // Number of representatives per page
//        int currentPage = 1; // This should be retrieved from request parameters
//        int totalPages = (int) Math.ceil((double) totalCount / pageSize
//        request.setAttribute("totalPages", totalPages);
//        request.setAttribute("currentPage", currentPage);

        List<PositionDetailsDto> internships = new ArrayList<>();
        internships.add(new PositionDetailsDto(1L, "Software Developer Intern", "Tech Solutions", null, null));
        internships.add(new PositionDetailsDto(2L, "Web Developer Intern", "Web Innovators", null, null));

        request.setAttribute("internships", internships);
        request.setAttribute("students", students);
        request.getRequestDispatcher("/WEB-INF/pages/students.jsp").forward(request, response);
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
