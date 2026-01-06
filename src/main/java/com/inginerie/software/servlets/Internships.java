package com.inginerie.software.servlets;

import com.inginerie.software.common.ApplicationDto;
import com.inginerie.software.common.PositionDto;
import com.inginerie.software.common.Status;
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

        List<PositionDto> internships = new ArrayList<>();
        List<ApplicationDto> noApplications = new ArrayList<>();

        long oneDay = 24 * 60 * 60 * 1000;
        Date today = new Date();

        internships.add(new PositionDto(1L, "Java Developer", "Building scalable backends",
                "Java, Spring Boot", new Date(today.getTime() + (7 * oneDay)), 3, noApplications, Status.APPROVED));
        internships.add(new PositionDto(2L, "Frontend Intern", "Creating pixel-perfect UIs",
                "React, CSS, HTML", new Date(today.getTime() + (5 * oneDay)), 2, noApplications, Status.PENDING));
        internships.add(new PositionDto(3L, "QA Automation", "Testing for quality assurance",
                "Selenium, JUnit", new Date(today.getTime() + (10 * oneDay)), 1, noApplications, Status.APPROVED));
        internships.add(new PositionDto(4L, "DevOps Assistant", "CI/CD pipeline management",
                "Docker, Jenkins", new Date(today.getTime() + (3 * oneDay)), 1, noApplications, Status.REJECTED));
        request.setAttribute("internships", internships);
        request.getRequestDispatcher("WEB-INF/pages/internships.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {}
}
