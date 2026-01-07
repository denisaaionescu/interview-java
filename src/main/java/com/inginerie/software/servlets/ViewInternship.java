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
                "Work on developing software solutions.",
                "Knowledge of Java and web development.",
                date,
                5,
                null,
                Status.APPROVED
        );

        request.setAttribute("internship", internship);
        request.getRequestDispatcher("/WEB-INF/pages/viewInternship.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {}
}
