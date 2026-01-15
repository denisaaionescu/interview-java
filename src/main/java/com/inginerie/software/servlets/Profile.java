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
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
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
        ProfileDto profile;

        if (request.isUserInRole("COMPANY_REPRESENTATIVE")||request.isUserInRole("ADMIN")) {
            profile = createCompanyProfile();
        } else {
            profile = createStudentProfile();
        }

        request.setAttribute("profile", profile);
        request.getRequestDispatcher("/WEB-INF/pages/profile.jsp").forward(request, response);
    }

    private ProfileDto createStudentProfile() {
        Calendar cal = Calendar.getInstance();

        UserDto user = new UserDto(
                1L,
                "Maria",
                "Popescu",
                "maria.popescu@student.upt.ro",
                Status.APPROVED,
                null
        );

        FileDto cvFile = new FileDto(
                1L,
                "Maria_Popescu_CV.pdf",
                "application/pdf",
                new byte[0]
        );

        List<ApplicationDetailsDto> applications = new ArrayList<>();

        cal.set(2025, Calendar.NOVEMBER, 10);
        applications.add(new ApplicationDetailsDto(
                1L,
                "Maria Popescu",
                "Java Junior Developer",
                "TechCorp Solutions",
                cal.getTime(),
                "PENDING"
        ));

        cal.set(2025, Calendar.OCTOBER, 25);
        applications.add(new ApplicationDetailsDto(
                2L,
                "Maria Popescu",
                "React Frontend Intern",
                "SoftServe Inc.",
                cal.getTime(),
                "APPROVED"
        ));

        cal.set(2025, Calendar.OCTOBER, 15);
        applications.add(new ApplicationDetailsDto(
                3L,
                "Maria Popescu",
                "DevOps Trainee",
                "Continental Automotive",
                cal.getTime(),
                "REJECTED"
        ));

        cal.set(2025, Calendar.SEPTEMBER, 20);
        applications.add(new ApplicationDetailsDto(
                4L,
                "Maria Popescu",
                "QA Automation Engineer",
                "Hella",
                cal.getTime(),
                "PENDING"
        ));

        StudentDto student = new StudentDto(
                1L,
                2,
                "Passionate about software development and eager to learn new technologies. Strong problem-solving skills and team player.",
                "Computer Science",
                cvFile,
                applications
        );

        return new ProfileDto(user, student, applications);
    }

    private ProfileDto createCompanyProfile() {
        Calendar cal = Calendar.getInstance();

        CompanyProfileDto companyProfile = new CompanyProfileDto(
                1L,
                "TechCorp Solutions",
                "www.techcorp.com",
                "Software Development",
                "TechCorp Solutions is a leading software development company specializing in enterprise solutions and innovative technologies. With over 15 years of experience, we deliver cutting-edge software products and services to clients worldwide. We are passionate about fostering the next generation of tech talent and providing exceptional internship opportunities for aspiring developers to grow their skills in a dynamic, collaborative environment."
        );

        UserDto user = new UserDto(
                2L,
                "Ana",
                "Ionescu",
                "ana.ionescu@techcorp.com",
                Status.PENDING,
                companyProfile
        );

        List<PositionDetailsDto> positions = new ArrayList<>();

        cal.set(2025, Calendar.DECEMBER, 31);
        positions.add(new PositionDetailsDto(
                1L,
                "Software Engineering Intern",
                "TechCorp Solutions",
                cal.getTime(),
                Status.PENDING
        ));

        cal.set(2026, Calendar.JANUARY, 15);
        positions.add(new PositionDetailsDto(
                2L,
                "Backend Developer Intern",
                "TechCorp Solutions",
                cal.getTime(),
                Status.APPROVED
        ));

        cal.set(2025, Calendar.NOVEMBER, 30);
        positions.add(new PositionDetailsDto(
                3L,
                "Frontend Developer Intern",
                "TechCorp Solutions",
                cal.getTime(),
                Status.PENDING
        ));

        cal.set(2025, Calendar.OCTOBER, 20);
        positions.add(new PositionDetailsDto(
                4L,
                "Full Stack Developer Intern",
                "TechCorp Solutions",
                cal.getTime(),
                Status.REJECTED
        ));

        cal.set(2026, Calendar.FEBRUARY, 28);
        positions.add(new PositionDetailsDto(
                5L,
                "DevOps Engineer Intern",
                "TechCorp Solutions",
                cal.getTime(),
                Status.APPROVED
        ));

        return new ProfileDto(user, positions);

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

        // Find user by email using UserBean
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
            String contentType = photoPart.getContentType();
            String fileName = photoPart.getSubmittedFileName();

            try (InputStream fileContent = photoPart.getInputStream()) {
                byte[] photoBytes = fileContent.readAllBytes();
                studentBean.uploadStudentPhotoByEmail(userEmail, fileName, contentType, photoBytes);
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
            String contentType = cvPart.getContentType();
            String fileName = cvPart.getSubmittedFileName();

            try (InputStream fileContent = cvPart.getInputStream()) {
                byte[] cvBytes = fileContent.readAllBytes();
                studentBean.uploadStudentCV(student.getId(), fileName, contentType, cvBytes);
                LOG.info("CV uploaded successfully for user email: " + userEmail);
            } catch (Exception e) {
                LOG.severe("Error uploading CV: " + e.getMessage());
                e.printStackTrace();
            }
        }

        // Handle description update
        String description = request.getParameter("description");
        if (description != null && !description.trim().isEmpty()) {
            LOG.info("Processing description update for user email: " + userEmail);
            try {
                studentBean.updateStudentDescription(student.getId(), description);
                LOG.info("Description updated successfully for user email: " + userEmail);
            } catch (Exception e) {
                LOG.severe("Error updating description: " + e.getMessage());
                e.printStackTrace();
            }
        }

        // Redirect înapoi la pagina de profil
        response.sendRedirect(request.getContextPath() + "/Profile");
    }
}