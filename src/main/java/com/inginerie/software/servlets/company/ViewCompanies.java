package com.inginerie.software.servlets.company;

import com.inginerie.software.common.company.CompanyListViewDto;
import com.inginerie.software.ejb.CompanyBean;
import com.inginerie.software.ejb.UserBean;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.logging.Logger;

@WebServlet(name = "ViewCompanies", value = "/ViewCompanies")
public class ViewCompanies extends HttpServlet {
    private static final Logger LOG = Logger.getLogger(ViewCompanies.class.getName());

    //    private static final int DEFAULT_PAGE = 1;
    private static final int COMPANIES_ON_PAGE = 10;
    private static final int FIRST_PAGE = 1;

    @Inject
    UserBean userBean;

    @Inject
    CompanyBean companyBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String searchValue = request.getParameter("searchValue");
        String page = request.getParameter("page");
        int currentPage;
        try {
            currentPage = Integer.parseInt(page);

            CompanyListViewDto companyListView = companyBean.getCompanyListView(FIRST_PAGE, COMPANIES_ON_PAGE, currentPage, searchValue);

            request.setAttribute("companyListView", companyListView);
            request.getRequestDispatcher("/WEB-INF/pages/companies.jsp").forward(request, response);

        } catch (NumberFormatException e) {
            request.setAttribute("error", "Invalid page number. Showing first page.");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    }
}

