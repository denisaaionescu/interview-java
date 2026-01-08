package com.inginerie.software.servlets;

import com.inginerie.software.common.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

@WebServlet(name = "ViewInternship", value = "/ViewInternship")
public class ViewInternship extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Calendar cal = Calendar.getInstance();

        cal.set(2025, Calendar.NOVEMBER, 10);
        ApplicationDetailsDto app1 = new ApplicationDetailsDto(1L, "Maria Popescu", cal.getTime(), "PENDING");

        cal.set(2025, Calendar.NOVEMBER, 12);
        ApplicationDetailsDto app2 = new ApplicationDetailsDto(2L, "Ion Ionescu", cal.getTime(), "APPROVED");

        cal.set(2025, Calendar.NOVEMBER, 15);
        ApplicationDetailsDto app3 = new ApplicationDetailsDto(3L, "Ana Georgescu", cal.getTime(), "REJECTED");

        List<ApplicationDetailsDto> applications = new ArrayList<>();
        applications.add(app1);
        applications.add(app2);
        applications.add(app3);

        cal.set(2025, Calendar.DECEMBER, 31);
        PositionDto position = new PositionDto(
                1L,
                "Software Engineering Intern",
                "Work on developing software solutions for our enterprise clients. You will be part of a dynamic team working with modern technologies including Java, Spring Boot, and React. This is a great opportunity to gain hands-on experience in a professional environment.",
                "- Strong knowledge of Java and OOP principles\n- Familiarity with web development (HTML, CSS, JavaScript)\n- Understanding of databases (SQL)\n- Good communication skills\n- Ability to work in a team\n- Previous internship experience is a plus",
                cal.getTime(),
                5,
                applications,
                Status.APPROVED
        );

        CompanyProfileDto companyProfile = new CompanyProfileDto(1L, "TechCorp Solutions", "www.techcorp.com", "Software Development");
        UserDto companyRep = new UserDto(1L, "Ana", "Ionescu", "ana.ionescu@techcorp.com", "COMPANYREPRESENTATIVE", Status.APPROVED, companyProfile);

        ViewInternshipDto internship = new ViewInternshipDto(position, companyRep);

        request.setAttribute("internship", internship);
        request.getRequestDispatcher("/WEB-INF/pages/viewInternship.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    }
}