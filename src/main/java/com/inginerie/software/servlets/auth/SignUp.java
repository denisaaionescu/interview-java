package com.inginerie.software.servlets.auth;

import com.inginerie.software.common.Status;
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
@DeclareRoles({"STUDENT", "ADMIN","COMPANY_REPRESENTATIVE","DEPARTMENT_REPRESENTATIVE"})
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
        String role = request.getParameter("accountType").equals("Company") ? "COMPANY_REPRESENTATIVE" : "DEPARTMENT_REPRESENTATIVE";

        String companyName = request.getParameter("companyName");
        String domain = request.getParameter("domain");
        String website = request.getParameter("companyWebsite");
        String description = request.getParameter("companyDescription");

        userBean.createUser(firstName, lastName, email, password, status, role, companyName, domain, website, description);
        request.getSession().setAttribute("message", "INFO: Account created successfully. Please wait for approval.");
        response.sendRedirect(request.getContextPath()+"/Login");
    }
}