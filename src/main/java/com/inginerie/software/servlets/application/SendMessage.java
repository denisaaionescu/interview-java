package com.inginerie.software.servlets.application;

import com.inginerie.software.ejb.MessageBean;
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
import java.util.Date;
@DeclareRoles({"COMPANY_REPRESENTATIVE","DEPARTMENT_REPRESENTATIVE","STUDENT"})
@ServletSecurity(value = @HttpConstraint(rolesAllowed = {"COMPANY_REPRESENTATIVE","DEPARTMENT_REPRESENTATIVE","STUDENT"}),
        httpMethodConstraints = {@HttpMethodConstraint(value = "POST", rolesAllowed = {"COMPANY_REPRESENTATIVE","DEPARTMENT_REPRESENTATIVE","STUDENT"})})
@WebServlet(name = "SendMessage", value = "/SendMessage")
public class SendMessage extends HttpServlet {

    @Inject
    MessageBean messageBean;

    @Inject
    UserBean userBean;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            Long applicationId = Long.parseLong(request.getParameter("applicationId"));
            String content = request.getParameter("messageContent");

            Long userID = userBean.getUserIdByEmail(request.getUserPrincipal().getName());

            messageBean.createMessage(content, userID, applicationId);

            response.sendRedirect(request.getContextPath() + "/ViewApplication?id=" + applicationId);

        } catch (NumberFormatException | NullPointerException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid Application ID");
        }
    }
}
