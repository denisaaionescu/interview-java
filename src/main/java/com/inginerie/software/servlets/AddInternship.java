package com.inginerie.software.servlets;

import com.inginerie.software.common.PositionDetailsDto;
import com.inginerie.software.common.PositionDto;
import com.inginerie.software.common.Status;
import com.inginerie.software.common.ViewInternshipDto;
import com.inginerie.software.ejb.PositionBean;
import com.inginerie.software.ejb.UserBean;
import jakarta.inject.Inject;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;

@WebServlet(name = "AddInternship", value = "/AddInternship")
public class AddInternship extends HttpServlet {

    @Inject
    PositionBean positionBean;

    @Inject
    UserBean userBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse
            response) throws ServletException, IOException {
//        TODO

        request.getRequestDispatcher("/WEB-INF/pages/addInternship.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String title = request.getParameter("title");
        String description = request.getParameter("description");
        String applicationDeadlineStr = request.getParameter("applicationDeadline");
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date applicationDeadline = null;
        try {
            applicationDeadline = sdf.parse(applicationDeadlineStr);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
        Integer numberOfPositions = Integer.parseInt(request.getParameter("numberOfSlots"));
        String requirements = request.getParameter("requirements");

        Long userId = userBean.getUserIdByEmail(request.getUserPrincipal().getName());

        Status status = request.isUserInRole("DEPARTMENT_REPRESENTATIVE") ? Status.APPROVED : Status.PENDING;

        positionBean.createPosition(title, description, requirements, numberOfPositions, applicationDeadline, userId, status);

        response.sendRedirect(request.getContextPath() + "/Internships");
    }
}