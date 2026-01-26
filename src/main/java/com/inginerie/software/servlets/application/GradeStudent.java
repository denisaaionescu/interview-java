package com.inginerie.software.servlets.application;

import com.inginerie.software.ejb.ApplicationBean;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.logging.Logger;

@WebServlet(name = "GradeStudent", value = "/GradeStudent")
public class GradeStudent extends HttpServlet {
    private static final Logger LOG = Logger.getLogger(GradeStudent.class.getName());

    @Inject
    ApplicationBean applicationBean;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String applicationId = request.getParameter("applicationId");
        String finalGrade = request.getParameter("finalGrade");
        Long applicationIdLong = null;
        Integer grade = null;
        try {
            grade = Integer.parseInt(finalGrade);
            applicationIdLong = Long.parseLong(applicationId);
        } catch (NumberFormatException ex) {
            LOG.warning("Invalid requetst parameters: " + ex.getMessage());
            request.getSession().setAttribute("message", "Error: Invalid request parameters.");
            response.sendRedirect(request.getContextPath() + "/ViewApplication?id=" + applicationId);
            return;
        }


        try {
            applicationBean.updateApplicationGrade(applicationIdLong, grade);
        } catch (Exception e) {
            LOG.warning("Error updating application grade: " + e.getMessage());
            request.getSession().setAttribute("message", "Error: " +  e.getMessage());
        }
        response.sendRedirect(request.getContextPath() + "/ViewApplication?id=" + applicationId);
    }
}
