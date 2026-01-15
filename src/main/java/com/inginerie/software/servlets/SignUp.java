package com.inginerie.software.servlets;

import com.inginerie.software.common.CompanyProfileDto;
import com.inginerie.software.common.Status;
import com.inginerie.software.ejb.CompanyBean;
import com.inginerie.software.ejb.UserBean;
import com.inginerie.software.entities.CompanyProfile;
import jakarta.inject.Inject;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name="SignUp", value="/SignUp")
public class SignUp extends HttpServlet {

    @Inject
    UserBean userBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/WEB-INF/pages/signup.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String firstName = request.getParameter("representativeFirstName");
        String lastName = request.getParameter("representativeLastName");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        Status status = Status.PENDING;
        String role = request.getParameter("accountType").equals("Company") ? "COMPANY_REPRESENTATIVE" : "DEPARTMET_REPRESENTATIVE";

        String nameCompany = request.getParameter("companyName");
        String domain = request.getParameter("domain");
        String website = request.getParameter("companyWebsite");
        String description = request.getParameter("companyDescription");

        CompanyProfileDto companyProfileDto = new CompanyProfileDto(null, nameCompany, website, domain, description);

        userBean.createUser(firstName, lastName, email, password, companyProfileDto, status, role);

        request.getRequestDispatcher("").forward(request, response);
    }
}