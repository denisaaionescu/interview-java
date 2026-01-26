package com.inginerie.software.servlets.internship;

import com.inginerie.software.common.Status;
import com.inginerie.software.ejb.PositionBean;
import com.inginerie.software.ejb.UserBean;
import jakarta.annotation.security.DeclareRoles;
import jakarta.inject.Inject;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
@DeclareRoles({"STUDENT", "ADMIN","COMPANY_REPRESENTATIVE","DEPARTMENT_REPRESENTATIVE"})
@ServletSecurity(value = @HttpConstraint(rolesAllowed = {"COMPANY_REPRESENTATIVE","DEPARTMENT_REPRESENTATIVE"}),
        httpMethodConstraints = {@HttpMethodConstraint(value = "POST", rolesAllowed = {"COMPANY_REPRESENTATIVE","DEPARTMENT_REPRESENTATIVE"})})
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
        Integer numberOfPositions = null;
        try {
            numberOfPositions = Integer.parseInt(request.getParameter("numberOfSlots"));
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/AddInternship?=aadd");
        }
        String requirements = request.getParameter("requirements");

        Long userId = userBean.getUserIdByEmail(request.getUserPrincipal().getName());

        Status status = request.isUserInRole("DEPARTMENT_REPRESENTATIVE") ? Status.APPROVED : Status.PENDING;
        try {
            request.getSession().setAttribute("message", "INFO: creating internship position: ");
            positionBean.createPosition(title, description, requirements, numberOfPositions, applicationDeadline, userId, status);
        } catch (Exception e) {
            request.getSession().setAttribute("message", "Error creating internship position: " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/pages/addInternship.jsp").forward(request, response);
            return;
        }

        request.getSession().setAttribute("message", "INFO:Internship position created successfully.");
        response.sendRedirect(request.getContextPath() + "/ViewInternships");
    }
}