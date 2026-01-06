package com.inginerie.software.servlets;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

@WebServlet(name = "AddInternship", value = "/AddInternship")
public class AddInternship extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse
            response) throws ServletException, IOException {
//        TODO
        request.getRequestDispatcher("/WEB-INF/pages/addInternship.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
//        TODO
//        call the function for creating the position

        response.sendRedirect(request.getContextPath() + "/Internships");
    }
}