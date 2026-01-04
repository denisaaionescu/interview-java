package com.inginerie.software.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import javax.sql.rowset.serial.SerialException;
import java.io.IOException;

@WebServlet(name = "Internships", value = "/Internships")
public class Internships extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request,  HttpServletResponse response)
            throws ServletException, IOException {
//        TODO
//        Internships should be a list with data for all existing internships
//        request.setAttribute(internships, "internships");
        request.getRequestDispatcher("WEB-INF/pages/internships.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {}
}
