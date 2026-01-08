package com.inginerie.software.servlets;

import com.inginerie.software.common.PositionDto;
import com.inginerie.software.common.Status;
import com.inginerie.software.ejb.PositionBean;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.ws.rs.core.Response;

import java.io.IOException;
import java.util.Date;

@WebServlet(name = "ViewInternship", value = "/ViewInternship")
public class ViewInternship extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
//        TODO
//        Long internshipId = Long.parseLong(request.getParameter("id"));
//        PositionDto internship = PositionBean.findInternshipById(internshipId);

        Date date = new Date();
        PositionDto internship = new PositionDto(
                1L,
                "Software Engineering Intern",
                "Work on developing software solutions for our enterprise clients. You will be part of a dynamic team working with modern technologies including Java, Spring Boot, and React. This is a great opportunity to gain hands-on experience in a professional environment.",
                "- Strong knowledge of Java and OOP principles\n- Familiarity with web development (HTML, CSS, JavaScript)\n- Understanding of databases (SQL)\n- Good communication skills\n- Ability to work in a team\n- Previous internship experience is a plus",
                date,
                5,
                null,
                Status.APPROVED
        );

        request.setAttribute("internship", internship);
        request.setAttribute("companyName", "TechCorp Solutions");
        request.getRequestDispatcher("/WEB-INF/pages/viewInternship.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {}
}
