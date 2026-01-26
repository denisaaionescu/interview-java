package com.inginerie.software.servlets.profile;

import com.inginerie.software.common.*;
import com.inginerie.software.ejb.*;
import com.inginerie.software.entities.Student;
import com.inginerie.software.entities.User;
import jakarta.annotation.security.DeclareRoles;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Logger;
@DeclareRoles({"STUDENT", "ADMIN","COMPANY_REPRESENTATIVE","DEPARTMENT_REPRESENTATIVE"})
@ServletSecurity(value = @HttpConstraint(rolesAllowed = {"STUDENT", "ADMIN","COMPANY_REPRESENTATIVE","DEPARTMENT_REPRESENTATIVE"}),
        httpMethodConstraints = {@HttpMethodConstraint(value = "POST", rolesAllowed = {"COMPANY_REPRESENTATIVE","DEPARTMENT_REPRESENTATIVE","ADMIN"})})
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

        ProfileDto profileDto = null;
        try {
            profileDto = profileBean.getProfileDto(userEmail, userIdParam);
        } catch (Exception e) {
            request.getSession().setAttribute("message", "Error: " + e.getMessage());
            response.sendRedirect(request.getContextPath() + "/ViewCompanies?page=1");
            return;
        }

        request.setAttribute("profileDto", profileDto);
        request.getRequestDispatcher("/WEB-INF/pages/profile.jsp").forward(request, response);
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        String userIdStr = request.getParameter("userId");

        try {
            if ("delete".equals(action) && userIdStr != null) {
                Long userIdToDelete = Long.parseLong(userIdStr);

                String currentUserEmail = request.getUserPrincipal().getName();
                User currentUser = userBean.findUserByEmail(currentUserEmail);

                boolean isSelfDelete = currentUser.getId().equals(userIdToDelete);
                boolean canDelete = request.isUserInRole("ADMIN") ||
                        request.isUserInRole("DEPARTMENT_REPRESENTATIVE") ||
                        isSelfDelete;

                if (canDelete) {
                    userBean.deleteUserAccount(userIdToDelete);

                    if (isSelfDelete) {
                        request.getSession().invalidate();
                        response.sendRedirect(request.getContextPath() + "/Login?message=AccountDeleted");
                    } else {
                        response.sendRedirect(request.getContextPath() + "/ViewCompanies?page=1");
                    }
                    return;
                } else {
                    throw new ServletException("Unauthorized deletion attempt.");
                }
            }

            // ... (Aici rămâne restul logicii pentru approve, reject, assign etc.) ...
            else if ("approve".equals(action)) {
                // logica ta existentă
                // ...
                response.sendRedirect(request.getContextPath() + "/Profile?id=" + userIdStr);
            }
            // ... etc ...

        } catch (Exception e) {
            // ACUM 'userIdStr' ESTE VIZIBIL AICI
            e.printStackTrace(); // Vezi eroarea în consolă
            request.getSession().setAttribute("message", "Error: " + e.getMessage());

            // Redirect corect în caz de eroare
            if (userIdStr != null && !userIdStr.isEmpty()) {
                response.sendRedirect(request.getContextPath() + "/Profile?id=" + userIdStr);
            } else {
                response.sendRedirect(request.getContextPath() + "/ViewCompanies");
            }
        }
    }


}
