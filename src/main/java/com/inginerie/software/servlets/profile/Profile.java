package com.inginerie.software.servlets.profile;

import com.inginerie.software.common.*;
import com.inginerie.software.ejb.*;
import com.inginerie.software.entities.Student;
import com.inginerie.software.entities.User;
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

@WebServlet(name = "Profile", value = "/Profile")
@MultipartConfig
public class Profile extends HttpServlet {

    private static final Logger LOG = Logger.getLogger(Profile.class.getName());

    @Inject
    private StudentBean studentBean;

    @Inject
    private UserBean userBean;

    @Inject
    private FileBean fileBean;

    @Inject
    ProfileBean profileBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String userEmail = request.getUserPrincipal().getName();
        String userIdParam = request.getParameter("id");

        ProfileDto profileDto = profileBean.getProfileDto(userEmail, userIdParam);

        request.setAttribute("profileDto", profileDto);
        request.getRequestDispatcher("/WEB-INF/pages/profile.jsp").forward(request, response);
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get the authenticated user's email
        String userEmail = request.getUserPrincipal() != null ? request.getUserPrincipal().getName() : null;

        if (userEmail == null) {
            LOG.warning("No authenticated user found");
            response.sendRedirect(request.getContextPath() + "/Profile");
            return;
        }

        // Check for approve/reject actions
        String action = request.getParameter("action");

        if ("approve".equals(action) || "reject".equals(action)) {
            // Handle company profile approval/rejection
            String userIdParam = request.getParameter("userId");

            if (userIdParam != null && !userIdParam.isEmpty()) {
                try {
                    Long userId = Long.parseLong(userIdParam);
                    Status newStatus = "approve".equals(action) ? Status.APPROVED : Status.REJECTED;

                    userBean.updateUserStatus(userId, newStatus);
                    LOG.info("User " + userId + " status changed to " + newStatus + " by " + userEmail);

                    if ("approve".equals(action)) {
                        request.getSession().setAttribute("flashMessage", "Company profile has been successfully approved!");
                        request.getSession().setAttribute("flashType", "success");
                    } else {
                        request.getSession().setAttribute("flashMessage", "Company profile has been rejected.");
                        request.getSession().setAttribute("flashType", "warning");
                    }

                    response.sendRedirect(request.getContextPath() + "/Profile?id=" + userId);
                    return;
                } catch (NumberFormatException e) {
                    LOG.warning("Invalid user ID format: " + userIdParam);
                } catch (Exception e) {
                    LOG.severe("Error updating user status: " + e.getMessage());
                }
            }
            response.sendRedirect(request.getContextPath() + "/Companies");
            return;
        }

        // Check if this is a multipart request (file upload) or regular form (description update)
        String contentType = request.getContentType();
        boolean isMultipart = contentType != null && contentType.toLowerCase().startsWith("multipart/form-data");

        if (!isMultipart) {
            // Handle non-multipart requests (description update)
            String description = request.getParameter("description");
            if (description != null && !description.trim().isEmpty()) {
                LOG.info("Processing description update for user email: " + userEmail);
                try {
                    User user = userBean.findUserByEmail(userEmail);
                    if (user != null && user instanceof Student) {
                        Student student = (Student) user;
                        studentBean.updateStudentDescription(student.getId(), description);
                        LOG.info("Description updated successfully for user email: " + userEmail);
                    } else {
                        LOG.warning("User is not a student or not found: " + userEmail);
                    }
                } catch (Exception e) {
                    LOG.severe("Error updating description: " + e.getMessage());
                    e.printStackTrace();
                }
            }
            response.sendRedirect(request.getContextPath() + "/Profile");
            return;
        }

        // Handle multipart requests (photo/CV upload)
        User user = userBean.findUserByEmail(userEmail);
        if (user == null) {
            LOG.warning("User not found with email: " + userEmail);
            response.sendRedirect(request.getContextPath() + "/Profile");
            return;
        }

        // Check if user is a Student
        if (!(user instanceof Student)) {
            LOG.warning("User with email " + userEmail + " is not a student. Photo upload is only available for students.");
            response.sendRedirect(request.getContextPath() + "/Profile");
            return;
        }

        Student student = (Student) user;

        // Handle photo upload
        Part photoPart = request.getPart("photo");
        if (photoPart != null && photoPart.getSize() > 0) {
            LOG.info("Processing photo upload for user email: " + userEmail);
            String photoContentType = photoPart.getContentType();
            String fileName = photoPart.getSubmittedFileName();

            try (InputStream fileContent = photoPart.getInputStream()) {
                byte[] photoBytes = fileContent.readAllBytes();
                fileBean.uploadStudentPhotoByEmail(userEmail, fileName, photoContentType, photoBytes);
                LOG.info("Photo uploaded successfully for user email: " + userEmail);
            } catch (Exception e) {
                LOG.severe("Error uploading photo: " + e.getMessage());
                e.printStackTrace();
            }
        }

        // Handle CV upload
        Part cvPart = request.getPart("cvFile");
        if (cvPart != null && cvPart.getSize() > 0) {
            LOG.info("Processing CV upload for user email: " + userEmail);
            String cvContentType = cvPart.getContentType();
            String fileName = cvPart.getSubmittedFileName();

            try (InputStream fileContent = cvPart.getInputStream()) {
                byte[] cvBytes = fileContent.readAllBytes();
                fileBean.uploadStudentCVByEmail(userEmail, fileName, cvContentType, cvBytes);
                LOG.info("CV uploaded successfully for user email: " + userEmail);
            } catch (Exception e) {
                LOG.severe("Error uploading CV: " + e.getMessage());
                e.printStackTrace();
            }
        }

        response.sendRedirect(request.getContextPath() + "/Profile");
    }
}