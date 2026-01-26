package com.inginerie.software.servlets.application;

import com.inginerie.software.common.Status;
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
        Long internshipId = null;
        try {
            internshipId = Long.parseLong(request.getParameter("id"));
        } catch (NumberFormatException e) {
            throw new RuntimeException(e);
        }
        StudentProfileDto student = studentBean.getStudentProfileDtoByEmail(request.getUserPrincipal().getName());

        if (student != null && student.isHasInternship()) {
            request.getSession().setAttribute("message", "Error: You already have an internship and cannot apply for another one.");
            response.sendRedirect(request.getContextPath() + "/ViewInternship?id=" + internshipId);
            return;
        }

        request.setAttribute("student", student);
        request.setAttribute("internshipId", internshipId);
        request.getRequestDispatcher("/WEB-INF/pages/applyInternship.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get form parameters from multipart request
        Long internshipId = Long.parseLong(request.getParameter("internshipId"));
        String studentid = request.getParameter("studentId");
        Part cvPart = request.getPart("cvFile");

        String messageContent = request.getParameter("messageContent");

        String receivedStatus = request.getParameter("status");
        Status status = null;
        if(receivedStatus !=null && !receivedStatus.equals("")){
            status = Status.valueOf(receivedStatus);
        }else {
            status = Status.PENDING;
        }

        try {
            applicationBean.createApplicationWithMessage(internshipId, studentid, messageContent, cvPart, status);
        } catch (EJBException e) {
            LOG.severe("Error applying for internship: " + e.getMessage());
            request.getSession().setAttribute("message", "Error applying for internship: " + e.getMessage());
        }
        response.sendRedirect(request.getContextPath() + "/ViewInternship?id=" + internshipId);
    }
}