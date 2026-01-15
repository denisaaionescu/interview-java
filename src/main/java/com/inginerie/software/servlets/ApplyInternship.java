package com.inginerie.software.servlets;

import com.inginerie.software.common.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "ApplyInternship", value = "/ApplyInternship")
public class ApplyInternship extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // TODO: Replace mock data with real Bean call
        // Get internship ID from request
        // Long internshipId = Long.parseLong(request.getParameter("id"));
        // Get logged in student from session
        // User currentUser = (User) session.getAttribute("user");
        // StudentDto student = studentBean.getStudentProfile(currentUser.getId());

        String internshipId = request.getParameter("id");

        UserDto user = new UserDto(
                1L,
                "Maria",
                "Popescu",
                "maria.popescu@student.upt.ro",
                Status.APPROVED,
                null
        );

        FileDto cvFile = new FileDto(
                1L,
                "Maria_Popescu_CV.pdf",
                "application/pdf",
                new byte[0]
        );

        StudentDto student = new StudentDto(
                1L,
                2,
                "Passionate about software development and eager to learn new technologies.",
                "Computer Science",
                null,  // pfp
                cvFile, // cv
                null
        );

        request.setAttribute("user", user);
        request.setAttribute("student", student);
        request.setAttribute("internshipId", internshipId);
        request.getRequestDispatcher("/WEB-INF/pages/applyInternship.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // TODO: Handle form submission
        // Get internship ID
        String internshipId = request.getParameter("internshipId");
        // Get description (if updated)
        // String description = request.getParameter("description");
        // Handle CV file upload
        // Part filePart = request.getPart("cvFile");
        // Create application and save to database

        response.sendRedirect(request.getContextPath() + "/ViewInternship?id=" + internshipId);
    }
}