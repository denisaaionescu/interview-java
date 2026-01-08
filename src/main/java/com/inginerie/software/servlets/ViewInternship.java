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
import java.util.Date;
import java.util.List;

@WebServlet(name = "ViewInternship", value = "/ViewInternship")
public class ViewInternship extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Mock Students
        StudentDto student1 = new StudentDto(1L, "Maria Popescu", 2, "Computer Science", "Maria_Popescu_CV.pdf");
        StudentDto student2 = new StudentDto(2L, "Ion Ionescu", 3, "Software Engineering", "Ion_Ionescu_CV.pdf");
        StudentDto student3 = new StudentDto(3L, "Ana Georgescu", 2, "Computer Science", "Ana_Georgescu_CV.pdf");

        // Mock Applications
        Calendar cal = Calendar.getInstance();

        cal.set(2025, Calendar.NOVEMBER, 10);
        ApplicationDto app1 = new ApplicationDto(1L, student1, "Software Engineering Intern", "PENDING", null, null, cal.getTime());

        cal.set(2025, Calendar.NOVEMBER, 12);
        ApplicationDto app2 = new ApplicationDto(2L, student2, "Software Engineering Intern", "APPROVED", "Great technical skills, good communication", "9.5", cal.getTime());

        cal.set(2025, Calendar.NOVEMBER, 15);
        ApplicationDto app3 = new ApplicationDto(3L, student3, "Software Engineering Intern", "REJECTED", "Lacks required experience", "6.0", cal.getTime());

        List<ApplicationDto> applications = new ArrayList<>();
        applications.add(app1);
        applications.add(app2);
        applications.add(app3);

        // Mock Company
        CompanyProfileDto companyProfile = new CompanyProfileDto(1L, "TechCorp Solutions", "www.techcorp.com", "Software Development");
        UserDto companyRep = new UserDto(1L, "Ana", "Ionescu", "ana.ionescu@techcorp.com", "COMPANYREPRESENTATIVE", Status.APPROVED, companyProfile);

        // Mock ViewInternshipDto
        cal.set(2025, Calendar.DECEMBER, 31);
        ViewInternshipDto internship = new ViewInternshipDto();
        internship.setId(1L);
        internship.setTitle("Software Engineering Intern");
        internship.setDescription("Work on developing software solutions for our enterprise clients. You will be part of a dynamic team working with modern technologies including Java, Spring Boot, and React. This is a great opportunity to gain hands-on experience in a professional environment.");
        internship.setRequirements("- Strong knowledge of Java and OOP principles\n- Familiarity with web development (HTML, CSS, JavaScript)\n- Understanding of databases (SQL)\n- Good communication skills\n- Ability to work in a team\n- Previous internship experience is a plus");
        internship.setApplicationDeadline(cal.getTime());
        internship.setNumberOfSlots(5);
        internship.setStatus(Status.APPROVED);
        internship.setApplications(applications);
        internship.setCompanyRepresentative(companyRep);

        request.setAttribute("internship", internship);
        request.getRequestDispatcher("/WEB-INF/pages/viewInternship.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    }
}