package com.inginerie.software.servlets;

import com.inginerie.software.common.ApplicationDto;
import com.inginerie.software.common.PositionDetailsDto;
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
//        Internships with pending status should be first in the list
//        After list is created, it should be filtered based on user role
//        If user is department representative (all internships are shown)
//        If user is student (only approved internships are shown)
//        If user is company representative (only their internships are shown)
//        List <PositionDetailsDto> internships = PositionBean.getAllPositionsDetails();
//        This function retrieves all company names from the database for filtering purposes
//        List <String> companiesNames = PositionBean.getAllCompaniesNames();

//        MOCK DATA
        List <String> companiesNames = new ArrayList<>();
        companiesNames.add("TechCorp");
        companiesNames.add("DataSolutions");
        companiesNames.add("MarketMinds");
        companiesNames.add("InnovateX");
        companiesNames.add("DesignHub");
        List <PositionDetailsDto> internships = new ArrayList<>();
        internships.add(new PositionDetailsDto(1L, "Software Engineer Intern", "TechCorp", new Date(), Status.PENDING));
        internships.add(new PositionDetailsDto(2L, "Data Analyst Intern", "DataSolutions", new Date(), Status.APPROVED));
        internships.add(new PositionDetailsDto(3L, "Marketing Intern", "MarketMinds", new Date(), Status.REJECTED));
        internships.add(new PositionDetailsDto(4L, "Product Manager Intern", "InnovateX", new Date(), Status.APPROVED));

//        Mock data for pagination
        int totalPages = 10;
        Long currentPage;
        if (request.getParameter("page") == null || request.getParameter("page").isEmpty()) {
            currentPage = 1L;
        } else {
            currentPage = Long.parseLong(request.getParameter("page"));
        }
//        int totalCount = 20; // Total number of internships per page
//        int pageSize = 2;
//        int totalPages = (int) Math.ceil((double) totalCount / pageSize);

        request.setAttribute("currentPage", currentPage);
        request.setAttribute("totalPages", totalPages);

        request.setAttribute("internships", internships);
        request.setAttribute("companiesNames", companiesNames);
        request.getRequestDispatcher("WEB-INF/pages/internships.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
//        TODO: handle delete internship action
    }
}
