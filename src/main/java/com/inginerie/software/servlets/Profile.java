package com.inginerie.software.servlets;

import com.inginerie.software.common.*;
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
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
//TODO   În mod normal, într-o aplicație reală, ar arăta așa:
//
//  @Override
//  protected void doGet(HttpServletRequest request, HttpServletResponse response)
//          throws ServletException, IOException {
//
//      HttpSession session = request.getSession();
//      User currentUser = (User) session.getAttribute("user"); // sau "loggedInUser"
//
//      if (currentUser == null) {
//          // Redirect la login dacă nu e nimeni logat
//          response.sendRedirect("Login");
//          return;
//      }
//
//      ProfileDto profile;
//
//      // Verifică rolul utilizatorului din sesiune
//      if (currentUser.getRole() == Role.COMPANY) {
//          // Încarcă profilul companiei bazat pe currentUser.getId()
//          profile = companyBean.getCompanyProfile(currentUser.getId());
//      } else if (currentUser.getRole() == Role.STUDENT) {
//          // Încarcă profilul studentului bazat pe currentUser.getId()
//          profile = studentBean.getStudentProfile(currentUser.getId());
//      } else {
//          // Department sau alt rol
//          response.sendError(HttpServletResponse.SC_FORBIDDEN);
//          return;
//      }
//
//      request.setAttribute("profile", profile);
//      request.getRequestDispatcher("/WEB-INF/pages/profile.jsp").forward(request, response);
//  }
//
//  Pașii:
//  1. Obții sesiunea: request.getSession()
//  2. Extragi utilizatorul logat din sesiune: session.getAttribute("user")
//  3. Verifici rolul: currentUser.getRole()
//  4. Încarci profilul corespunzător din baza de date folosind Bean-uri
//
        // Get the authenticated user's email from the principal
        String userEmail = request.getUserPrincipal() != null ? request.getUserPrincipal().getName() : null;

        if (userEmail == null) {
            LOG.warning("No authenticated user found");
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Please log in to view your profile");
            return;
        }

        LOG.info("Loading profile for user email: " + userEmail);

        ProfileDto profile;

        // Check user role and load appropriate profile from database
        if (request.isUserInRole("COMPANY_REPRESENTATIVE") || request.isUserInRole("ADMIN")) {
            // Load company profile from database
            profile = userBean.getCompanyProfileByEmail(userEmail);
            if (profile == null) {
                LOG.warning("Company profile not found for email: " + userEmail);
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "Profile not found");
                return;
            }
        } else {
            // Load student profile from database
            profile = studentBean.getStudentProfileByEmail(userEmail);
            if (profile == null) {
                LOG.warning("Student profile not found for email: " + userEmail);
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "Profile not found");
                return;
            }
        }

        request.setAttribute("profile", profile);
        request.getRequestDispatcher("/WEB-INF/pages/profile.jsp").forward(request, response);
    }



    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get the authenticated user's email from the principal
        String userEmail = request.getUserPrincipal() != null ? request.getUserPrincipal().getName() : null;

        if (userEmail == null) {
            LOG.warning("No authenticated user found for photo upload");
            response.sendRedirect(request.getContextPath() + "/Profile");
            return;
        }

        LOG.info("Processing request for user email: " + userEmail);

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
                studentBean.uploadStudentPhotoByEmail(userEmail, fileName, photoContentType, photoBytes);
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
                studentBean.uploadStudentCV(student.getId(), fileName, cvContentType, cvBytes);
                LOG.info("CV uploaded successfully for user email: " + userEmail);
            } catch (Exception e) {
                LOG.severe("Error uploading CV: " + e.getMessage());
                e.printStackTrace();
            }
        }

        // Redirect înapoi la pagina de profil
        response.sendRedirect(request.getContextPath() + "/Profile");
    }
}