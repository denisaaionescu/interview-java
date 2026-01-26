package com.inginerie.software.servlets.profile;

import com.inginerie.software.common.Status;
import com.inginerie.software.ejb.UserBean;
import jakarta.annotation.security.DeclareRoles;
import jakarta.inject.Inject;
import jakarta.servlet.annotation.HttpConstraint;
import jakarta.servlet.annotation.HttpMethodConstraint;
import jakarta.servlet.annotation.ServletSecurity;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
@DeclareRoles({"STUDENT", "ADMIN","COMPANY_REPRESENTATIVE","DEPARTMENT_REPRESENTATIVE"})
@ServletSecurity(value = @HttpConstraint(rolesAllowed = {"ADMIN","DEPARTMENT_REPRESENTATIVE"}),
        httpMethodConstraints = {@HttpMethodConstraint(value = "POST", rolesAllowed = {"DEPARTMENT_REPRESENTATIVE","ADMIN"})})
@WebServlet(name = "ApproveRejectProfile", value = "/ApproveRejectProfile")
public class ApproveRejectProfile extends HttpServlet {

    @Inject
    UserBean userBean;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {

        String userIdParam = request.getParameter("userId");
        String action = request.getParameter("action");

        try {
            Long userId = Long.parseLong(userIdParam);
            Status newStatus = "approve".equals(action) ? Status.APPROVED : Status.REJECTED;
            userBean.updateUserStatus(userId, newStatus);

            if ("approve".equals(action)) {
                userBean.updateUserStatus(userId, Status.APPROVED);
                request.getSession().setAttribute("message", "Info: Company approved successfully.");

                response.sendRedirect(request.getContextPath() + "/Profile?id=" + userId);

            } else if ("reject".equals(action)) {
                userBean.deleteUserAccount(userId);

                request.getSession().setAttribute("message", "Info: Company rejected and deleted successfully.");

                response.sendRedirect(request.getContextPath() + "/ViewCompanies?page=1");
            }

            String message = newStatus == Status.APPROVED
                    ? "INFO:Company successfully approved"
                    : "INFO:Company successfully rejected";
            request.getSession().setAttribute("message", message);

        } catch (Exception e) {
            request.getSession().setAttribute("message", "Error: " + e.getMessage());
            response.sendRedirect(request.getContextPath() + "/ViewCompanies?page=1");
        }
    }
}
