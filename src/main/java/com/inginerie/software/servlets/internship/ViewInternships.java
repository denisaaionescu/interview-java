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

        String success = request.getParameter("success");
        if (success != null && success.equals("true")) {
            request.setAttribute("message", "Internship position created successfully.");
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

        Integer currentPage = Integer.parseInt(page);
        PositionListViewDto positionListView = positionBean.getPositionListView(currentPage, companyUserId, searchValue);

        request.setAttribute("positionListView", positionListView);
        request.getRequestDispatcher("/WEB-INF/pages/internships.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    }
}


