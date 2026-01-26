package com.inginerie.software.servlets.profile;

import com.inginerie.software.common.student.FileDto;
import com.inginerie.software.ejb.FileBean;
import jakarta.annotation.security.DeclareRoles;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.HttpConstraint;
import jakarta.servlet.annotation.ServletSecurity;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
@DeclareRoles({"STUDENT", "ADMIN", "COMPANY_REPRESENTATIVE", "DEPARTMENT_REPRESENTATIVE"})
@ServletSecurity(value = @HttpConstraint(rolesAllowed = {"STUDENT", "ADMIN", "COMPANY_REPRESENTATIVE", "DEPARTMENT_REPRESENTATIVE"}))
@WebServlet(name = "ViewCv", value = "/ViewCv")
public class ViewCv extends HttpServlet {
    @Inject
    private FileBean fileBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Long fileId = Long.parseLong(request.getParameter("id"));
        FileDto file = fileBean.findById(fileId);

        if (file != null) {
            response.setContentType(file.getFileType());
            // Use "inline" instead of "attachment" to display in browser
            response.setHeader("Content-Disposition", "inline; filename=\"" + file.getFileName() + "\"");
            response.setContentLength(file.getContent().length);
            response.getOutputStream().write(file.getContent());
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "CV not found");
        }
    }
}
