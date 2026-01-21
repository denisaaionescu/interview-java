package com.inginerie.software.servlets.profile;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "EditPositionProfile", value = "/EditPositionProfile")
public class EditPositionProfile extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Implementation for GET request to edit position profile
        request.getRequestDispatcher("/WEB-INF/pages/editPositionProfile.jsp").forward(request, response);
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
//        // Implementation for POST request to save edited student profile
        response.sendRedirect(request.getContextPath() + "/EditPositionProfile");
    }

}
