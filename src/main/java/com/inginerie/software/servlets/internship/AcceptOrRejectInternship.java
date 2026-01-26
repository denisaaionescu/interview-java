package com.inginerie.software.servlets.internship;

import com.inginerie.software.common.Status;
import com.inginerie.software.ejb.PositionBean;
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
@ServletSecurity(value = @HttpConstraint(rolesAllowed = {"ADMIN","DEPARTMENT_REPRESENTATIVE"}),
        httpMethodConstraints = {@HttpMethodConstraint(value = "POST", rolesAllowed = {"DEPARTMENT_REPRESENTATIVE","ADMIN"})})
@WebServlet(name = "AcceptOrRejectInternship", value = "/AcceptOrRejectInternship")
public class AcceptOrRejectInternship extends HttpServlet {

    @Inject
    PositionBean positionBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {}

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        String positionId = request.getParameter("positionId");

        if (action != null && positionId != null) {
            try {
                Long posId = Long.parseLong(positionId);

                if ("approve".equals(action)) {
                    positionBean.updatePositionStatus(posId, Status.APPROVED);
                    request.getSession().setAttribute("message", "Info: Internship approved successfully.");

                    response.sendRedirect(request.getContextPath() + "/ViewInternship?id=" + positionId);

                } else if ("reject".equals(action)) {
                    positionBean.deletePosition(posId);
                    request.getSession().setAttribute("message", "Info: Internship rejected and deleted.");

                    response.sendRedirect(request.getContextPath() + "/ViewInternships?page=1");
                }

            } catch (NumberFormatException e) {
                request.getSession().setAttribute("message", "Error: Invalid ID.");
                response.sendRedirect(request.getContextPath() + "/ViewInternships?page=1");
            } catch (Exception e) {
                request.getSession().setAttribute("message", "Error processing request: " + e.getMessage());
                response.sendRedirect(request.getContextPath() + "/ViewInternships?page=1");
            }
        } else {
            response.sendRedirect(request.getContextPath() + "/ViewInternships?page=1");
        }
    }
}
