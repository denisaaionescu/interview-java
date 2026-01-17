package com.inginerie.software.servlets;

import com.inginerie.software.common.*;
import com.inginerie.software.common.student.StudentProfileDto;
import com.inginerie.software.common.user.UserProfileDto;
import com.inginerie.software.ejb.*;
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

    @Inject
    PositionBean positionBean;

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

        Long internshipId = Long.parseLong(request.getParameter("internshipId"));
        // Get form parameters from multipart request
        String email = request.getParameter("email");
        Long studentId = userBean.getUserIdByEmail(email);
        StudentProfileDto student = studentBean.findStudentById(studentId);

        // Check if student has already applied to this internship
        if (applicationBean.hasStudentApplied(internshipId, studentId)) {
            LOG.warning("Student with ID " + studentId + " has already applied to internship " + internshipId);
            response.sendRedirect(request.getContextPath() + "/Internships");
            return;
        }


        // Handle CV file upload
        Part cvPart = request.getPart("cvFile");
        if (cvPart != null && cvPart.getSize() > 0) {
            LOG.info("Processing CV upload for user email: " + email);

            String cvContentType = cvPart.getContentType();
            String fileName = cvPart.getSubmittedFileName();

            try (InputStream fileContent = cvPart.getInputStream()) {
                byte[] cvBytes = fileContent.readAllBytes();
                fileBean.uploadStudentCV(studentId, fileName, cvContentType, cvBytes);
                LOG.info("CV uploaded successfully for user email: " + email);
            } catch (Exception e) {
                LOG.severe("Error uploading CV: " + e.getMessage());
                throw new ServletException("Error uploading CV", e);
            }
        }

        // Get the message content from the form
        String messageContent = request.getParameter("messageContent");

        // Create application with message
        applicationBean.createApplicationWithMessage(internshipId, studentId, messageContent);


        response.sendRedirect(request.getContextPath() + "/ViewInternship?id=" + internshipId);
    }
}