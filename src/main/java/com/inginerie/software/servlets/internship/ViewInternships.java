package com.inginerie.software.servlets.internship;

import com.inginerie.software.common.position.PositionListViewDto;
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

import java.util.logging.Logger;
@DeclareRoles({"STUDENT", "ADMIN","COMPANY_REPRESENTATIVE","DEPARTMENT_REPRESENTATIVE"})
@ServletSecurity(value = @HttpConstraint(rolesAllowed = {"STUDENT", "ADMIN","COMPANY_REPRESENTATIVE","DEPARTMENT_REPRESENTATIVE"}),
        httpMethodConstraints = {@HttpMethodConstraint(value = "POST", rolesAllowed = {"DEPARTMENT_REPRESENTATIVE","ADMIN","COMPANY_REPRESENTATIVE"})})
@WebServlet(name = "ViewInternships", value = "/ViewInternships")
public class ViewInternships extends HttpServlet {

    private static final Logger LOG = Logger.getLogger(ViewInternships.class.getName());

    @Inject
    private PositionBean positionBean;

    @Inject
    private UserBean userBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String searchValue = request.getParameter("searchValue");
        String page = request.getParameter("page");

        try {
            int currentPage = (page != null && !page.isEmpty()) ? Integer.parseInt(page) : 1;

            Long companyUserId = null;
            if (request.isUserInRole("COMPANY_REPRESENTATIVE")) {
                String userEmail = request.getRemoteUser();
                if (userEmail != null) {
                    companyUserId = userBean.getUserIdByEmail(userEmail);
                }
            }

            String userEmail = request.getUserPrincipal().getName();
            PositionListViewDto positionListView = positionBean.getPositionListView(currentPage, companyUserId, searchValue, userEmail);

            request.setAttribute("positionListView", positionListView);
            request.getRequestDispatcher("/WEB-INF/pages/internships.jsp").forward(request, response);

        } catch (Exception e) {
            request.getSession().setAttribute("message", "Error: " +  e.getMessage());
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("deleteAll".equals(action)) {
            boolean isCompany = request.isUserInRole("COMPANY_REPRESENTATIVE");
            boolean isDepOrAdmin = request.isUserInRole("DEPARTMENT_REPRESENTATIVE") || request.isUserInRole("ADMIN");

            if (isCompany) {
                String userEmail = request.getRemoteUser();
                Long currentUserId = null;
                if (userEmail != null) {
                    currentUserId = userBean.getUserIdByEmail(userEmail);
                }

                if (currentUserId != null) {
                    positionBean.deleteAllPositions(currentUserId, true);
                    request.getSession().setAttribute("message", "Info: All your internships and their applications have been deleted.");
                }
            }
            else if (isDepOrAdmin) {
                positionBean.deleteAllPositions(null, false);
                request.getSession().setAttribute("message", "Info: All internships in the system have been deleted.");
            }
            else {
                request.getSession().setAttribute("message", "Error: Unauthorized action.");
            }
        }
        response.sendRedirect(request.getContextPath() + "/ViewInternships?page=1");
    }
}


