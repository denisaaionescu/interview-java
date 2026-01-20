package com.inginerie.software.servlets.profile;

import com.inginerie.software.common.student.StudentEditProfileDto;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "EditStudentProfile", value = "/EditStudentProfile")
public class EditStudentProfile extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//        // Implementation for GET request to edit student profile
        StudentEditProfileDto mockStudent = new StudentEditProfileDto(
                1L,
                "Andrei",
                "Popescu",
                "andrei.popescu@student.upt.ro",
                "parolaSecreta",
                "Informatica Aplicata",
                "student",
                3,
                null,
                null
        );
        request.setAttribute("student", mockStudent);
        request.getRequestDispatcher("/WEB-INF/pages/editStudentProfile.jsp").forward(request, response);

    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
//        // Implementation for POST request to save edited student profile
        response.sendRedirect(request.getContextPath() + "/EditStudentProfile");
  }
}
