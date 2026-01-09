package com.inginerie.software.servlets;

import com.inginerie.software.common.*;
import com.inginerie.software.ejb.PositionBean;
import com.inginerie.software.entities.Application;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@WebServlet(name = "ViewApplication", value = "/ViewApplication")
public class ViewApplication extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
//        TODO
//        Long applicationId = Long.parseLong(request.getParameter("id"));
//        This method should retrieve application details based on the application ID
//        ApplicationDto application = ApplicationBean.getApplicationDetails(applicationId);

//        MOCK DATA
        Date date = new Date();
        List<MessageDto> messages = new ArrayList<>();
        messages.add(new MessageDto(1L, 2L, "Hello, I would like to know more about the internship.", date));
        messages.add(new MessageDto(2L, 1L, "Sure, what would you like to know?", date));
        messages.add(new MessageDto(1L, 2L, "What are the working hours?", date));
        messages.add(new MessageDto(2L, 1L, "The working hours are flexible, typically 9 AM to 5 PM.", date));
        messages.add(new MessageDto(1L, 2L, "Thank you for the information!", date));

        StudentDetailsDto student = new StudentDetailsDto(1L, "Patrickak", "SAnnebunescu", "patrickaksannebunescu@gmail.com", "Computer Science", false);
        ApplicationDto application = new ApplicationDto(1L, "Software Engineer Intern", Status.PENDING, null, null, date, student, messages);

        UserDto companyProfile = new UserDto(1L, "Mircea", "Popescu", "mirceaPopescu@gmail.com", null, new CompanyProfileDto(1L, "Google", "www.google.com", "Domeniu", null));

        request.setAttribute("user", companyProfile);
        request.setAttribute("application", application);
        request.getRequestDispatcher("/WEB-INF/pages/viewApplication.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
//        TODO: logic to handle accept or reject application
        Long applicationId = Long.parseLong(request.getParameter("applicationId"));
        response.sendRedirect("ViewApplication?id=" + applicationId);
    }
}
