package com.inginerie.software.servlets.student;

import com.inginerie.software.common.student.ExportGradesDto;
import com.inginerie.software.ejb.StudentBean;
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
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
@DeclareRoles({"STUDENT", "ADMIN","COMPANY_REPRESENTATIVE","DEPARTMENT_REPRESENTATIVE"})
@ServletSecurity(value = @HttpConstraint(rolesAllowed = { "ADMIN","DEPARTMENT_REPRESENTATIVE"}))
@WebServlet(name = "ExportStudentsGrades", value = "/ExportStudentsGrades")
public class ExportStudentsGrades extends HttpServlet {

    @Inject
    StudentBean studentBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        List<ExportGradesDto> exportGradesDtoList = studentBean.getStudentsWithGrades();

        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=Student_Grades.xlsx");

        try (Workbook workbook = new XSSFWorkbook();
             OutputStream out = response.getOutputStream()) {

            Sheet sheet = workbook.createSheet("Grades Report");

            CellStyle headerStyle = workbook.createCellStyle();
            Font font = workbook.createFont();
            font.setBold(true);
            headerStyle.setFont(font);

            Row headerRow = sheet.createRow(0);
            String[] columns = {"First Name", "Last Name", "Grade"};

            for (int i = 0; i < columns.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(columns[i]);
                cell.setCellStyle(headerStyle);
            }

            int rowIdx = 1;
            for (ExportGradesDto gradeDto : exportGradesDtoList) {
                Row row = sheet.createRow(rowIdx++);

                row.createCell(0).setCellValue(gradeDto.getFirstName());
                row.createCell(1).setCellValue(gradeDto.getLastName());

                if (gradeDto.getGrade() != null) {
                    row.createCell(2).setCellValue(gradeDto.getGrade());
                } else {
                    row.createCell(2).setCellValue("N/A");
                }
            }

            for (int i = 0; i < columns.length; i++) {
                sheet.autoSizeColumn(i);
            }
            workbook.write(out);
            out.flush();
        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Eroare la generarea fișierului Excel.");
        }
    }
}
