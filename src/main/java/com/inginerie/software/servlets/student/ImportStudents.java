package com.inginerie.software.servlets.student;

import com.inginerie.software.common.student.StudentInputDto;
import com.inginerie.software.ejb.StudentBean;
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
import java.util.ArrayList;
import java.util.List;
@DeclareRoles({"STUDENT", "ADMIN","COMPANY_REPRESENTATIVE","DEPARTMENT_REPRESENTATIVE"})
@ServletSecurity(value = @HttpConstraint(rolesAllowed = {"ADMIN","DEPARTMENT_REPRESENTATIVE"}),
        httpMethodConstraints = {@HttpMethodConstraint(value = "POST", rolesAllowed = {"DEPARTMENT_REPRESENTATIVE","ADMIN"})})
@WebServlet(name = "ImportStudents", value = "/ImportStudents")
@MultipartConfig
public class ImportStudents extends HttpServlet {

    @Inject
    private StudentBean studentBean;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Part filePart = request.getPart("excelFile");

        if (filePart == null) {
            String error = "{\"error\": \"No file uploaded\"}";
            request.getSession().setAttribute("error", error);
            response.sendRedirect(request.getContextPath() + "/ViewStudents");
            return;
        }

        String fileName = filePart.getSubmittedFileName();
        InputStream inputStream = filePart.getInputStream();

        try {
            List<StudentInputDto> students = studentBean.parseExcelFile(inputStream, fileName);

            int successCount = 0;
            int failCount = 0;
            List<String> errors = new ArrayList<>();

            for (StudentInputDto studentData : students) {
                try {
                    studentBean.createStudent( //TODO fix to create user
                            studentData.getFirstName(),
                            studentData.getLastName(),
                            studentData.getEmail(),
                            studentData.getPasswordHash(),
                            studentData.getMajor(),
                            studentData.getYear()
                    );
                    successCount++;
                } catch (Exception e) {
                    failCount++;
                    errors.add("Error importing " + studentData.getEmail() + ": " + e.getMessage());
                }
            }

            response.setContentType("application/json");
            response.setCharacterEncoding("UTF-8");

            String errorMessages = errors.isEmpty() ? "" : ", \"errors\": [\"" + String.join("\", \"", errors) + "\"]";
            String outcome = String.format(
                    "{\"success\": %d, \"failed\": %d%s}",
                    successCount, failCount, errorMessages
            );
            request.getSession().setAttribute("outcome", outcome);
            response.sendRedirect(request.getContextPath() + "/ViewStudents?page=1");

        } catch (Exception e) {
            String error = "{\"error\": \"" + e.getMessage() + "\"}";
            request.getSession().setAttribute("error", error);
            response.sendRedirect(request.getContextPath() + "/ViewStudents?page=1");
        } finally {
            inputStream.close();
        }
    }
}
