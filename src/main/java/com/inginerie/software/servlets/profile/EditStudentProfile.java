package com.inginerie.software.servlets.profile;

import com.inginerie.software.common.student.StudentEditProfileDto;
import com.inginerie.software.ejb.StudentBean;
import jakarta.annotation.security.DeclareRoles;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
@DeclareRoles({"STUDENT", "ADMIN","COMPANY_REPRESENTATIVE","DEPARTMENT_REPRESENTATIVE"})
@ServletSecurity(value = @HttpConstraint(rolesAllowed = {"STUDENT", "ADMIN","DEPARTMENT_REPRESENTATIVE"}),
        httpMethodConstraints = {@HttpMethodConstraint(value = "POST", rolesAllowed = {"STUDENT","DEPARTMENT_REPRESENTATIVE","ADMIN"})})
@WebServlet(name = "EditStudentProfile", value = "/EditStudentProfile")
@MultipartConfig
public class EditStudentProfile extends HttpServlet {

    @Inject
    StudentBean studentBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idParam = request.getParameter("id");
        String userEmail = request.getUserPrincipal().getName();
        boolean isStaff = request.isUserInRole("ADMIN") || request.isUserInRole("DEPARTMENT_REPRESENTATIVE");

        StudentEditProfileDto dto = studentBean.getProfileData(idParam, userEmail, isStaff);

        if (dto == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        request.setAttribute("student", dto);
        request.setAttribute("canEditFull", isStaff);
        request.getRequestDispatcher("/WEB-INF/pages/editStudentProfile.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            String studentIdStr = request.getParameter("studentId");
            if (studentIdStr == null || studentIdStr.isEmpty()) {
                response.sendRedirect(request.getContextPath() + "/Students");
                return;
            }
            Long studentId = Long.parseLong(studentIdStr);

            boolean isStaff = request.isUserInRole("ADMIN") || request.isUserInRole("DEPARTMENT_REPRESENTATIVE");

            studentBean.updateStudent(
                    studentId,
                    isStaff,
                    request.getParameter("firstName"),
                    request.getParameter("lastName"),
                    request.getParameter("email"),
                    request.getParameter("major"),
                    request.getParameter("year"),
                    request.getParameter("password"),
                    request.getParameter("description"),
                    request.getPart("photo"),
                    request.getPart("cv")
            );
            request.getSession().setAttribute("message", "INFO:Successfully updated profile");
            response.sendRedirect(request.getContextPath() + "/Profile?id=" + studentId);

        } catch (Exception ex) {
            ex.printStackTrace();
            request.getSession().setAttribute("message", "ERROR: " + ex.getMessage());
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Update failed: " + ex.getMessage());
        }
    }
}
