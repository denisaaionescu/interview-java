package com.inginerie.software.servlets;

import com.inginerie.software.common.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

@WebServlet(name = "Profile", value = "/Profile")
public class Profile extends HttpServlet {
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
        String profileType = request.getParameter("type");

        ProfileDto profile;

        if ("company".equals(profileType)) {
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
                Status.APPROVED,
                companyProfile
        );

        List<PositionDetailsDto> positions = new ArrayList<>();

        cal.set(2025, Calendar.DECEMBER, 31);
        positions.add(new PositionDetailsDto(
                1L,
                "Software Engineering Intern",
                "TechCorp Solutions",
                cal.getTime(),
                Status.APPROVED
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
        String description = request.getParameter("description");

        // TODO: Salvează descrierea în baza de date
        // Exemplu: studentBean.updateDescription(userId, description);

        // Redirect înapoi la pagina de profil
        response.sendRedirect(request.getContextPath() + "/Profile");
    }
}