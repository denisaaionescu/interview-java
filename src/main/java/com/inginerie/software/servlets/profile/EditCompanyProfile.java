package com.inginerie.software.servlets.profile;

import com.inginerie.software.common.*;
import com.inginerie.software.common.company.CompanyProfileDto;
import com.inginerie.software.common.position.PositionTableDto;
import com.inginerie.software.common.user.UserProfileDto;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

@WebServlet(name = "EditCompanyProfile", value = "/EditCompanyProfile")
public class EditCompanyProfile extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {


        UserProfileDto profile = createCompanyProfile();
        
        request.setAttribute("profile", profile);
        request.getRequestDispatcher("/WEB-INF/pages/editCompanyProfile.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String companyName = request.getParameter("companyName");
        String domain = request.getParameter("domain");
        String website = request.getParameter("website");
        String description = request.getParameter("description");
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String email = request.getParameter("email");

        // TODO: Save to database
        // companyService.updateProfile(companyId, companyName, domain, website, description);
        // userService.updateUser(userId, firstName, lastName, email);

        // Redirect back to profile
        response.sendRedirect(request.getContextPath() + "/Profile?type=company");
    }
    // Load current company profile data
    private UserProfileDto createCompanyProfile() {
        Calendar cal = Calendar.getInstance();

        CompanyProfileDto companyProfile = new CompanyProfileDto(
                1L,
                "TechCorp Solutions",
                "www.techcorp.com",
                "Software Development",
                "TechCorp Solutions is a leading software development company specializing in enterprise solutions and innovative technologies."
        );

//        TODO
        UserProfileDto user = new UserProfileDto(
                2L,
                "Ana",
                "Ionescu",
                "ana.ionescu@techcorp.com",
                Status.APPROVED,
                companyProfile,
                null,
                null
        );

        List<PositionTableDto> positions = new ArrayList<>();

//        TODO
        return null;
//        return new UserProfileDto(user, positions);
    }
}
