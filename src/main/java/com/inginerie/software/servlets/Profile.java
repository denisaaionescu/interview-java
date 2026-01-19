package com.inginerie.software.servlets;

import com.inginerie.software.common.*;
import com.inginerie.software.common.student.StudentProfileDto;
import com.inginerie.software.common.user.UserProfileDto;
import com.inginerie.software.ejb.FileBean;
import com.inginerie.software.ejb.RoleBean;
import com.inginerie.software.ejb.StudentBean;
import com.inginerie.software.ejb.UserBean;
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
    RoleBean roleBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String userEmail = request.getUserPrincipal().getName();
        String userIdParam = request.getParameter("id");

        StudentProfileDto studentProfileDto = null;
        UserProfileDto userProfileDto = null;

        boolean isStudent = false;
        if (userIdParam != null && !userIdParam.isEmpty()) {
            LOG.info("Viewing other profile: " + userEmail);
            if (roleBean.getRoleByEmail(userEmail).equals("STUDENT")) {
                isStudent = true;
                studentProfileDto = studentBean.getStudentProfileDtoByEmail(userEmail);
            } else {
                userProfileDto = userBean.getUserProfileDtoByEmail(userEmail);
            }


        } else {
            LOG.info("Viewing own profile: " + userEmail);

            if (request.isUserInRole("STUDENT")) {
                isStudent = true;
                studentProfileDto = studentBean.getStudentProfileDtoByEmail(userEmail);
            } else {
                userProfileDto = userBean.getUserProfileDtoByEmail(userEmail);
            }
        }

        ProfileDto profileDto = new ProfileDto(
            userProfileDto,
            studentProfileDto,
            isStudent
        );

        request.setAttribute("profileDto", profileDto);
        request.getRequestDispatcher("/WEB-INF/pages/profile.jsp").forward(request, response);

//        String targetEmail = userEmail; // Default: view own profile
//
//        if (userIdParam != null && !userIdParam.isEmpty()) {
//            try {
//                Long targetUserId = Long.parseLong(userIdParam);
//                // Get email of the user we want to view
//                // TODO
//                UserProfileDto targetUserProfileDto = userBean.findUserById(targetUserId);
//                if (targetUserProfileDto != null) {
//                    targetEmail = targetUserProfileDto.getEmail();
//                    LOG.info("Viewing profile of user: " + targetEmail);
//                } else {
//                    LOG.warning("User not found with ID: " + targetUserId);
//                    response.sendError(HttpServletResponse.SC_NOT_FOUND, "User not found");
//                    return;
//                }
//            } catch (NumberFormatException e) {
//                LOG.warning("Invalid user ID format: " + userIdParam);
//                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid user ID");
//                return;
//            }
//        }
//
//        UserProfileDto profile;
//
//        // Load profile based on target user's email
//        profile = studentBean.getStudentProfileByEmail(targetEmail);
//
//        if (profile == null) {
//            // If not a student, try loading as company/department representative
//            profile = userBean.getCompanyProfileByEmail(targetEmail);
//        }
//
//        if (profile == null) {
//            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Profile not found");
//            return;
//        }
//
//        // Set attribute to indicate if viewing own profile (for edit permissions)
//        request.setAttribute("isOwnProfile", targetEmail.equals(userEmail));
//        request.setAttribute("profile", profile);
//        request.getRequestDispatcher("/WEB-INF/pages/profile.jsp").forward(request, response);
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