package com.inginerie.software.servlets.application;

import com.inginerie.software.common.student.StudentProfileDto;
import com.inginerie.software.common.user.UserProfileDto;
import com.inginerie.software.ejb.*;
import jakarta.annotation.security.DeclareRoles;
import jakarta.ejb.EJBException;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import java.io.IOException;
import java.util.logging.Logger;
@DeclareRoles({"STUDENT", "ADMIN","COMPANY_REPRESENTATIVE","DEPARTMENT_REPRESENTATIVE"})
@ServletSecurity(value = @HttpConstraint(rolesAllowed = {"STUDENT"}),
        httpMethodConstraints = {@HttpMethodConstraint(value = "POST", rolesAllowed = {"STUDENT"})})
@WebServlet(name = "ApplyInternship", value = "/ApplyInternship")
@MultipartConfig
public class ApplyInternship extends HttpServlet {
    @Inject
    UserBean userBean;

    @Inject
    StudentBean studentBean;

    @Inject
    ApplicationBean applicationBean;

    private static final Logger LOG = Logger.getLogger(ApplyInternship.class.getName());

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Long internshipId = Long.parseLong(request.getParameter("id"));
        Long userID = userBean.getUserIdByEmail(request.getUserPrincipal().getName());

        StudentProfileDto student = studentBean.findStudentById(userID);
//        TODO
        UserProfileDto user = userBean.findUserById(userID);


        request.setAttribute("user", user);
        request.setAttribute("student", student);
        request.setAttribute("internshipId", internshipId);
        request.getRequestDispatcher("/WEB-INF/pages/applyInternship.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get form parameters from multipart request
        Long internshipId = Long.parseLong(request.getParameter("internshipId"));
        String studentEmail = request.getParameter("email");
        Part cvPart = request.getPart("cvFile");

        String messageContent = request.getParameter("messageContent");

        try {
            applicationBean.createApplicationWithMessage(internshipId, studentEmail, messageContent, cvPart);
        } catch (EJBException e) {
            LOG.severe("Error applying for internship: " + e.getMessage());
            request.getSession().setAttribute("message", "Error applying for internship: " + e.getMessage());
        }
        response.sendRedirect(request.getContextPath() + "/ViewInternship?id=" + internshipId);
    }
}