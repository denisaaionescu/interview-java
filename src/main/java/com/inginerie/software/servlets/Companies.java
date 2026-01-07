package com.inginerie.software.servlets;

import com.inginerie.software.common.CompanyDetailsDto;
import com.inginerie.software.common.Status;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "Companies", value = "/Companies")
public class Companies extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
//        TODO
//        companies should be a list with CompanyDetails object
//        CompanyDetails contains: id (Long, is the id of the user who created the company profile), name (String), domain (String), website (String), status (Status enum)

        List<CompanyDetailsDto> companies = new ArrayList<>();
        companies.add(new CompanyDetailsDto(3L, "SoftVision", "Software Development", "https://www.softvision.com", Status.PENDING));
        companies.add(new CompanyDetailsDto(1L, "Google", "Technology", "https://about.google", Status.APPROVED));
        companies.add(new CompanyDetailsDto(2L, "Continental", "Automotive", "https://www.continental.com", Status.APPROVED));
        companies.add(new CompanyDetailsDto(4L, "Startup Hub", "Incubator", "https://startuphub.ro", Status.REJECTED));


        request.setAttribute("companies", companies);
        request.getRequestDispatcher("/WEB-INF/pages/companies.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {}
}
