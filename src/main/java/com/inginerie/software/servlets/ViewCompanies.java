package com.inginerie.software.servlets;

import com.inginerie.software.common.company.CompanyTableDto;
import com.inginerie.software.ejb.CompanyBean;
import com.inginerie.software.ejb.UserBean;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;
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

        int companyPorfileCount = companyBean.countAllCompanies();
        int totalPages = (int) Math.ceil((float) companyPorfileCount / COMPANIES_ON_PAGE);

        int currentPage;
        String pageParam = request.getParameter("page");
        try {
            currentPage = Integer.parseInt(pageParam);
            if (totalPages <= 0) {
                currentPage = FIRST_PAGE;
            } else {
                currentPage = Math.clamp(currentPage, FIRST_PAGE, totalPages);
            }
        } catch (NumberFormatException e) {
            LOG.warning("Invalid page number");
            request.setAttribute("error", "Invalid page number. Showing first page.");
            currentPage = FIRST_PAGE;
        }
//
        List<CompanyTableDto> companies = companyBean.getSortedCompanyList(currentPage, COMPANIES_ON_PAGE);


//        TODO
//        List<UserDto> companiesRepresentatives = userBean.findAllUsersWithCompanyProfilePaginated(currentPage, companiesOnPage);
//        List<CompanyTableDto> companiesRepresentatives = null;

        request.setAttribute("currentPage", currentPage);
        request.setAttribute("companyRepsCount", companyPorfileCount);
        request.setAttribute("totalPages", totalPages);
        request.setAttribute("companiesRepresentatives", companies);

        request.getRequestDispatcher("/WEB-INF/pages/companies.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    }
}

