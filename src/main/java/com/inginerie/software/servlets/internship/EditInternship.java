package com.inginerie.software.servlets.internship;

import com.inginerie.software.common.position.PositionEditDto;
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
import java.text.SimpleDateFormat;
import java.util.Date;
@DeclareRoles({"STUDENT", "ADMIN","COMPANY_REPRESENTATIVE","DEPARTMENT_REPRESENTATIVE"})
@ServletSecurity(value = @HttpConstraint(rolesAllowed = {"ADMIN","COMPANY_REPRESENTATIVE","DEPARTMENT_REPRESENTATIVE"}),
        httpMethodConstraints = {@HttpMethodConstraint(value = "POST", rolesAllowed = {"COMPANY_REPRESENTATIVE","DEPARTMENT_REPRESENTATIVE"})})
@WebServlet(name = "EditInternship", value = "/EditInternship")
public class EditInternship extends HttpServlet {

    @Inject
    PositionBean positionBean;
    @Inject
    UserBean userBean;
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idParam = request.getParameter("id");

        if (idParam == null || idParam.isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing position ID");
            return;
        }

        Long currentUserId = (Long) request.getSession().getAttribute("userId");

        if (currentUserId == null) {
            String userEmail = request.getRemoteUser();
            if (userEmail != null) {
                currentUserId = userBean.getUserIdByEmail(userEmail);
                request.getSession().setAttribute("userId", currentUserId);
            }
        }
        boolean isCompany = request.isUserInRole("COMPANY_REPRESENTATIVE");

        PositionEditDto dto = positionBean.getPositionForEdit(Long.parseLong(idParam), currentUserId, isCompany);

        if (dto == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Position not found or access denied");
            return;
        }

        request.setAttribute("internship", dto);
        request.getRequestDispatcher("/WEB-INF/pages/editInternship.jsp").forward(request, response);
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String idParam = request.getParameter("id"); // Aici avem nevoie de hidden input in JSP!

        if (idParam == null || idParam.isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing position ID in form submission");
            return;
        }

        try {
            String title = request.getParameter("title");
            String description = request.getParameter("description");
            String requirements = request.getParameter("requirements");
            int slots = Integer.parseInt(request.getParameter("slots"));

            String deadlineStr = request.getParameter("applicationDeadline");
            Date deadline = new SimpleDateFormat("yyyy-MM-dd").parse(deadlineStr);
            Long currentUserId = (Long) request.getSession().getAttribute("userId");
            if (currentUserId == null) {
                String userEmail = request.getRemoteUser();
                if (userEmail != null) {
                    currentUserId = userBean.getUserIdByEmail(userEmail);
                }
            }

            boolean isCompany = request.isUserInRole("COMPANY_REPRESENTATIVE");

            positionBean.updatePositionProfile(
                    Long.parseLong(idParam),
                    title,
                    description,
                    requirements,
                    slots,
                    deadline,
                    currentUserId,
                    isCompany
            );

            response.sendRedirect(request.getContextPath() + "/ViewInternship?id=" + idParam);

        } catch (Exception ex) {
            ex.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Update failed: " + ex.getMessage());
        }
    }

}
