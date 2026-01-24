package com.inginerie.software.servlets.application;

import com.inginerie.software.common.Status;
import com.inginerie.software.ejb.ApplicationBean;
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
import java.util.logging.Logger;
@DeclareRoles({"COMPANY_REPRESENTATIVE","DEPARTMENT_REPRESENTATIVE"})
@ServletSecurity(value = @HttpConstraint(rolesAllowed = {"DEPARTMENT_REPRESENTATIVE","ADMIN"}),
        httpMethodConstraints = {@HttpMethodConstraint(value = "POST", rolesAllowed = {"DEPARTMENT_REPRESENTATIVE"})})
@WebServlet(name = "AcceptApplication", value = "/AcceptApplication")
public class AcceptApplication extends HttpServlet {
    private static final Logger LOG = Logger.getLogger(AcceptApplication.class.getName());

    @Inject
    ApplicationBean applicationBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Implementation for editing an application
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String applicationId = request.getParameter("applicationId");
        String action = request.getParameter("action");
        String interviewSummary = request.getParameter("interviewSummary");

        Status newStatus = null;
        if (action.equals("Reject")) {
            newStatus = Status.REJECTED;
        } else if (action.equals("Accept")) {
            newStatus = Status.APPROVED;
        }
        LOG.warning("action: " + action);

        applicationBean.updateApplicationStatus(applicationId, newStatus, interviewSummary);

        response.sendRedirect(request.getContextPath() + "/ViewApplication?id="+applicationId);
    }
}
