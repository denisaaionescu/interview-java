package com.inginerie.software.servlets;

import com.inginerie.software.common.company.CompanyTableDto;
import com.inginerie.software.ejb.UserBean;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "Companies", value = "/Companies")
public class Companies extends HttpServlet {

    private static final int PAGE_SIZE = 10;
    private static final int DEFAULT_PAGE = 1;
    private static final int MIN_PAGE = 1;

    @Inject
    UserBean userBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int pageSize = PAGE_SIZE;
        int currentPage = DEFAULT_PAGE;

        String pageParam = request.getParameter("page");
        if (pageParam != null && !pageParam.isEmpty()) {
            try {
                currentPage = Integer.parseInt(pageParam);
                if (currentPage < MIN_PAGE) {
                    currentPage = DEFAULT_PAGE;
                }
            } catch (NumberFormatException e) {
                currentPage = DEFAULT_PAGE;
            }
        }

        long companyRepsCount = userBean.countAllUsersWithCompanyProfile();
        int totalPages = (int) Math.ceil((double) companyRepsCount / pageSize);

        if (currentPage > totalPages && totalPages > 0) {
            currentPage = totalPages;
        }

//        TODO
//        List<UserDto> companiesRepresentatives = userBean.findAllUsersWithCompanyProfilePaginated(currentPage, pageSize);
        List<CompanyTableDto> companiesRepresentatives = null;

        request.setAttribute("totalPages", totalPages);
        request.setAttribute("currentPage", currentPage);
        request.setAttribute("companyRepsCount", companyRepsCount);
        request.setAttribute("companiesRepresentatives", companiesRepresentatives);

        request.getRequestDispatcher("/WEB-INF/pages/companies.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    }
}

