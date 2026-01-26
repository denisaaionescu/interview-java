package com.inginerie.software.servlets.company;

import com.inginerie.software.common.company.CompanyListViewDto;
import com.inginerie.software.ejb.CompanyBean;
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
        httpMethodConstraints = {@HttpMethodConstraint(value = "POST", rolesAllowed = {"DEPARTMENT_REPRESENTATIVE","ADMIN"})})
@WebServlet(name = "ViewCompanies", value = "/ViewCompanies")
public class ViewCompanies extends HttpServlet {
    private static final Logger LOG = Logger.getLogger(ViewCompanies.class.getName());

    @Inject
    UserBean userBean;

    @Inject
    CompanyBean companyBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String searchValue = request.getParameter("searchValue");
        String page = request.getParameter("page");

        try {
            int currentPage = (page != null && !page.isEmpty()) ? Integer.parseInt(page) : 1;

            String userEmail = request.getUserPrincipal().getName();
            CompanyListViewDto companyListView = companyBean.getCompanyListView(currentPage, searchValue, userEmail);

            request.setAttribute("companyListView", companyListView);
            request.getRequestDispatcher("/WEB-INF/pages/companies.jsp").forward(request, response);

        } catch (Exception e) {
            request.getSession().setAttribute("message", "Error: " + e.getMessage());
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("deleteAll".equals(action)) {
            boolean isAuthorized = request.isUserInRole("DEPARTMENT_REPRESENTATIVE") || request.isUserInRole("ADMIN");

            if (isAuthorized) {
                companyBean.deleteAllCompanies();
                request.getSession().setAttribute("message", "All companies and their associated data have been deleted successfully.");
            } else {
                request.getSession().setAttribute("message", "Unauthorized action! Only Department Representatives or Admins can perform this.");
            }
        }
        response.sendRedirect(request.getContextPath() + "/ViewCompanies?page=1");
    }
}

