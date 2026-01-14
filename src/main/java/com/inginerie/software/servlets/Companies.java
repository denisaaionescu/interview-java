package com.inginerie.software.servlets;

import com.inginerie.software.common.UserDto;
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

    @Inject
    UserBean userBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<UserDto> companiesRepresentatives = userBean.findAllUsersWithCompanyProfile();

        request.setAttribute("companiesRepresentatives", companiesRepresentatives);
        request.getRequestDispatcher("/WEB-INF/pages/companies.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    }
}

