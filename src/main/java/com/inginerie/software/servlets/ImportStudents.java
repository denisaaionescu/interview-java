package com.inginerie.software.servlets;

import com.inginerie.software.common.StudentCreationDto;
import com.inginerie.software.common.StudentDetailsDto;
import com.inginerie.software.common.StudentDto;
import com.inginerie.software.ejb.StudentBean;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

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
            request.setAttribute("error", error);
            request.getRequestDispatcher("/WEB-INF/jsp/student.jsp").forward(request, response);
            return;
        }

        String fileName = filePart.getSubmittedFileName();
        InputStream inputStream = filePart.getInputStream();

        try {
            List<StudentCreationDto> students = studentBean.parseExcelFile(inputStream, fileName);

            int successCount = 0;
            int failCount = 0;
            List<String> errors = new ArrayList<>();

            for (StudentCreationDto studentData : students) {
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
            request.setAttribute("outcome", outcome);
            request.getRequestDispatcher("/WEB-INF/jsp/student.jsp").forward(request, response);
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"error\": \"" + e.getMessage() + "\"}"); //TODO how exacly is the request vs the response handled?
        } finally {
            inputStream.close();
        }
    }
}
