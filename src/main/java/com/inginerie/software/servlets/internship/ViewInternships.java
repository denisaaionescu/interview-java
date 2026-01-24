package com.inginerie.software.servlets.internship;

import com.inginerie.software.common.position.PositionListViewDto;
import com.inginerie.software.ejb.PositionBean;
import com.inginerie.software.ejb.UserBean;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

import java.util.logging.Logger;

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

        Object success = request.getSession().getAttribute("message");
        if (success != null && success.toString().equals("true")) {
            request.setAttribute("message", success);
        }

        String searchValue = request.getParameter("searchValue");
        String page = request.getParameter("page");

        Long companyUserId = null;

        if (request.isUserInRole("COMPANY_REPRESENTATIVE")) {
            String userEmail = request.getRemoteUser();
            if (userEmail != null) {
                companyUserId = userBean.getUserIdByEmail(userEmail);
            }
        }

        Integer currentPage = null;
        try {
            currentPage = Integer.parseInt(page);
        } catch (NumberFormatException e) {
            currentPage = 1;
        }
        PositionListViewDto positionListView = positionBean.getPositionListView(currentPage, companyUserId, searchValue);

        request.setAttribute("positionListView", positionListView);
        request.getRequestDispatcher("/WEB-INF/pages/internships.jsp").forward(request, response);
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
                    request.getSession().setAttribute("message", "All your internships and their applications have been deleted.");
                }
            }
            else if (isDepOrAdmin) {
                positionBean.deleteAllPositions(null, false);
                request.getSession().setAttribute("message", "All internships in the system have been deleted.");
            }
            else {
                request.getSession().setAttribute("message", "Unauthorized action.");
            }
        }
        response.sendRedirect(request.getContextPath() + "/ViewInternships");
    }
}


