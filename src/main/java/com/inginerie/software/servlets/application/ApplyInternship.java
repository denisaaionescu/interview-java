package com.inginerie.software.servlets.application;

import com.inginerie.software.common.student.StudentProfileDto;
import com.inginerie.software.common.user.UserProfileDto;
import com.inginerie.software.ejb.*;
import jakarta.ejb.EJBException;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Logger;

@WebServlet(name = "ApplyInternship", value = "/ApplyInternship")
@MultipartConfig
public class ApplyInternship extends HttpServlet {
    @Inject
    UserBean userBean;

    @Inject
    StudentBean studentBean;

    @Inject
    ApplicationBean applicationBean;

    @Inject
    FileBean fileBean;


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

        } catch (EJBException e) {
            LOG.severe("Error applying for internship: " + e.getMessage());
            response.sendRedirect(request.getContextPath() + "/Internships?message= " + e.getMessage());
            return;
        }

        applicationBean.createApplicationWithMessage(internshipId, studentEmail, messageContent, cvPart);

        response.sendRedirect(request.getContextPath() + "/ViewInternship?id=" + internshipId);
    }
}