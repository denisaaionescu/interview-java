package com.inginerie.software.servlets.internship;

import com.inginerie.software.common.Status;
import com.inginerie.software.common.position.PositionViewDto;
import com.inginerie.software.ejb.PositionBean;
import com.inginerie.software.ejb.UserBean;
import com.inginerie.software.entities.User;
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
@DeclareRoles({"STUDENT", "ADMIN","COMPANY_REPRESENTATIVE","DEPARTMENT_REPRESENTATIVE"})
@ServletSecurity(value = @HttpConstraint(rolesAllowed = {"STUDENT", "ADMIN","COMPANY_REPRESENTATIVE","DEPARTMENT_REPRESENTATIVE"}),
        httpMethodConstraints = {@HttpMethodConstraint(value = "POST", rolesAllowed = {"DEPARTMENT_REPRESENTATIVE"})})
@WebServlet(name = "ViewInternship", value = "/ViewInternship")
public class ViewInternship extends HttpServlet {

    private static final Logger LOG = Logger.getLogger(ViewInternship.class.getName());

    @Inject
    private PositionBean positionBean;

    @Inject
    private UserBean userBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Object message = request.getSession().getAttribute("message");
        if (message != null && !message.toString().isEmpty()) {
            request.setAttribute("message", message.toString());
            request.getSession().removeAttribute("message");
        }

        String idParam = request.getParameter("id");

        if (idParam == null || idParam.isEmpty()) {
            LOG.warning("No internship ID provided");
            response.sendRedirect(request.getContextPath() + "/ViewInternship");
            return;
        }

        Long internshipId = Long.parseLong(idParam);
        LOG.info("Fetching internship details for ID: " + internshipId);

        Long currentUserId = null;
        String userRole = null;

        if (request.getUserPrincipal() != null) {
            String userEmail = request.getUserPrincipal().getName();
            User user = userBean.findUserByEmail(userEmail);

            if (user != null) {
                currentUserId = user.getId();
            }

            if (request.isUserInRole("STUDENT")) {
                userRole = "STUDENT";
            } else if (request.isUserInRole("COMPANY_REPRESENTATIVE")) {
                userRole = "COMPANY_REPRESENTATIVE";
            } else if (request.isUserInRole("DEPARTMENT_REPRESENTATIVE")) {
                userRole = "DEPARTMENT_REPRESENTATIVE";
            } else if (request.isUserInRole("ADMIN")) {
                userRole = "ADMIN";
            }
        } else {
            LOG.warning("No authenticated user found");
        }

        PositionViewDto dto = positionBean.getViewInternshipDetails(internshipId, currentUserId, userRole);

        if (dto == null) {
            LOG.warning("Internship not found with ID: " + internshipId);
            response.sendRedirect(request.getContextPath() + "/ViewInternship");
            return;
        }

        request.setAttribute("internship", dto);
        request.getRequestDispatcher("/WEB-INF/pages/viewInternship.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        String positionId = request.getParameter("positionId");

        if (action != null && positionId != null) {
            try {
                Long posId = Long.parseLong(positionId);
                if (action.equals("approve")) {
                    positionBean.updatePositionStatus(posId, Status.APPROVED);
                    request.getSession().setAttribute("message", "Successfully approved the internship.");
                } else if (action.equals("reject")) {
                    positionBean.updatePositionStatus(posId, Status.REJECTED);
                    request.getSession().setAttribute("message", "Successfully rejected the internship.");
                }
            } catch (NumberFormatException e) {
                throw new RuntimeException(e);
            }
        }

        response.sendRedirect(request.getContextPath() + "/ViewInternship?id=" + positionId);
    }
}
