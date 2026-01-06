package com.inginerie.software.servlets;

import com.inginerie.software.common.PositionDto;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "ViewInternship", value = "/ViewInternship")
public class ViewInternship extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
//        TODO
//        Long internshipId = Long.parseLong(request.getParameter("id"));
//        PositionDto internship = beam.findInternshipById(internshipId);
//        request.setAttribute("internshipId", internship);

        request.getRequestDispatcher("/WEB-INF/pages/viewInternship.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {}
}
