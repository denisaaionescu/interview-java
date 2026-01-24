package com.inginerie.software.servlets.application;

import com.inginerie.software.common.application.ApplicationViewDto;
import com.inginerie.software.common.position.PositionProfileDto;
import com.inginerie.software.common.user.UserProfileDto;
import com.inginerie.software.ejb.ApplicationBean;
import com.inginerie.software.ejb.PositionBean;
import com.inginerie.software.ejb.UserBean;
import jakarta.annotation.security.DeclareRoles;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.HttpConstraint;
import jakarta.servlet.annotation.HttpMethodConstraint;
import jakarta.servlet.annotation.ServletSecurity;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
@DeclareRoles({"STUDENT", "ADMIN","COMPANY_REPRESENTATIVE","DEPARTMENT_REPRESENTATIVE"})
@ServletSecurity(value = @HttpConstraint(rolesAllowed = {"STUDENT", "ADMIN","COMPANY_REPRESENTATIVE","DEPARTMENT_REPRESENTATIVE"}),
        httpMethodConstraints = {@HttpMethodConstraint(value = "POST", rolesAllowed = {"COMPANY_REPRESENTATIVE","DEPARTMENT_REPRESENTATIVE"})})
@WebServlet(name = "ViewApplication", value = "/ViewApplication")
public class ViewApplication extends HttpServlet {
    @Inject
    UserBean userBean;

    @Inject
    ApplicationBean applicationBean;

    @Inject
    PositionBean positionBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Long applicationId = Long.parseLong(request.getParameter("id"));

        ApplicationViewDto applicationViewDto = applicationBean.findApplicationById(applicationId);

        if (applicationViewDto.getStudent() == null) {
            request.setAttribute("error", "Application data incomplete (no student).");
            request.setAttribute("application", applicationViewDto);
            request.getRequestDispatcher("/WEB-INF/pages/viewApplication.jsp").forward(request, response);
            return;
        }

        request.setAttribute("application", applicationViewDto);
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
