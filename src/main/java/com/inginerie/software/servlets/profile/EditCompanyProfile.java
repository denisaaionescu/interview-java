package com.inginerie.software.servlets.profile;

import com.inginerie.software.common.*;
import com.inginerie.software.common.company.CompanyEditProfileDto;
import com.inginerie.software.ejb.CompanyBean;
import com.inginerie.software.ejb.RoleBean;
import com.inginerie.software.ejb.UserBean;
import jakarta.annotation.security.DeclareRoles;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.HttpConstraint;
import jakarta.servlet.annotation.HttpMethodConstraint;
import jakarta.servlet.annotation.ServletSecurity;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@DeclareRoles({"STUDENT", "ADMIN","COMPANY_REPRESENTATIVE","DEPARTMENT_REPRESENTATIVE"})
@ServletSecurity(value = @HttpConstraint(rolesAllowed = {"ADMIN","COMPANY_REPRESENTATIVE","DEPARTMENT_REPRESENTATIVE"}),
        httpMethodConstraints = {@HttpMethodConstraint(value = "POST", rolesAllowed = {"COMPANY_REPRESENTATIVE","DEPARTMENT_REPRESENTATIVE","ADMIN"})})
@WebServlet(name = "EditCompanyProfile", value = "/EditCompanyProfile")
public class EditCompanyProfile extends HttpServlet {

    @Inject
    UserBean userBean;

    @Inject
    CompanyBean companyBean;

    @Inject
    RoleBean roleBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String currentUserEmail = request.getUserPrincipal().getName();

        String idParam = request.getParameter("id");

        Long targetUserId;

        if (idParam != null && !idParam.isEmpty() && roleBean.canUserEditOtherProfiles(currentUserEmail)) {
            try {
                targetUserId = Long.parseLong(idParam);
            } catch (NumberFormatException e) {
                targetUserId = userBean.getUserIdByEmail(currentUserEmail);
            }
        } else {
            targetUserId = userBean.getUserIdByEmail(currentUserEmail);
        }

        CompanyEditProfileDto profileDto = userBean.getCompanyEditProfile(targetUserId);

        request.setAttribute("profile", profileDto);
        request.getRequestDispatcher("/WEB-INF/pages/editCompanyProfile.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            Long userId = Long.parseLong(request.getParameter("userId"));
            Long companyId = Long.parseLong(request.getParameter("companyId"));

            String companyName = request.getParameter("companyName");
            String domain = request.getParameter("domain");
            String website = request.getParameter("website");
            String description = request.getParameter("description");

            String firstName = request.getParameter("firstName");
            String lastName = request.getParameter("lastName");
            String email = request.getParameter("email");

            String currentPrincipalEmail = request.getUserPrincipal().getName();
            Long currentLoggedInUserId = userBean.getUserIdByEmail(currentPrincipalEmail);
            boolean isSelfEdit = currentLoggedInUserId.equals(userId);

            companyBean.updateCompanyProfile(companyId, companyName, domain, website, description);

            userBean.updateUserContactDetails(userId, firstName, lastName, email);

            if (isSelfEdit && !currentPrincipalEmail.equalsIgnoreCase(email)) {
                request.logout();
                request.getSession().invalidate();
                response.sendRedirect(request.getContextPath() + "/Login?message=EmailChanged");
            } else {
                request.getSession().setAttribute("message", "INFO:Company profile updated successfully.");
                response.sendRedirect(request.getContextPath() + "/Profile?id=" + userId);
            }

        } catch (Exception ex) {
            ex.printStackTrace();

            String errorMessage = "Update failed.";
            String msg = ex.getMessage();
            if (msg == null && ex.getCause() != null) msg = ex.getCause().getMessage();

            if (msg != null && (msg.contains("Email already in use") || msg.contains("Duplicate entry"))) {
                errorMessage = "This email address is already taken.";
            }

            request.setAttribute("errorMessage", errorMessage);

            request.getRequestDispatcher("/WEB-INF/pages/editCompanyProfile.jsp").forward(request, response);
        }
    }
}
