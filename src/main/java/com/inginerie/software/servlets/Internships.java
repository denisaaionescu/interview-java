package com.inginerie.software.servlets;

import com.inginerie.software.common.ApplicationDto;
import com.inginerie.software.common.PositionDto;
import com.inginerie.software.common.Status;
import com.inginerie.software.ejb.PositionBean;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import javax.sql.rowset.serial.SerialException;
import java.io.IOException;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@WebServlet(name = "Internships", value = "/Internships")
public class Internships extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request,  HttpServletResponse response)
            throws ServletException, IOException {
//        TODO
//        internships shall be a list with InternshipDetails objects
//        InternshipDetails contains: id (Long), title (String), company (String), deadline (Date), status(Status enum)
//        Internships with pending status should be first in the list
//        After list is created, it should be filtered based on user role
//        If user is department representative (all internships are shown)
//        If user is student (only approved internships are shown)
//        If user is company representative (only their internships are shown)

//        request.setAttribute("internships", internships);
        request.getRequestDispatcher("WEB-INF/pages/internships.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {}
}
