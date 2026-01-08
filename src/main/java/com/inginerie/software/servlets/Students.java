package com.inginerie.software.servlets;

import com.inginerie.software.common.StudentDetailsDto;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "Students", value = "/Students")
public class Students extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request,  HttpServletResponse response)
        throws ServletException, IOException {
//        TODO
//        This function should return a list of all students with their details
//        List<StudentDetailsDto> students = StudentBean.getAllStudentsDetails();

//        MOCK DATA
        List<StudentDetailsDto> students = new ArrayList<>();

        students.add(new StudentDetailsDto(1L, "John", "Doe", "john.doe@student.ulbsibiu.ro", "Computer Science", true));
        students.add(new StudentDetailsDto(2L, "Jane", "Smith", "jane.smith@student.ulbsibiu.ro", "Software Engineering", false));
        students.add(new StudentDetailsDto(3L, "Alexandru", "Popescu", "alex.popescu@student.ulbsibiu.ro", "Computer Science", true));
        students.add(new StudentDetailsDto(4L, "Maria", "Ionescu", "maria.ionescu@student.ulbsibiu.ro", "Information Technology", false));
        students.add(new StudentDetailsDto(5L, "Andrei", "Vasilescu", "andrei.vasilescu@student.ulbsibiu.ro", "Software Engineering", true));

        request.setAttribute("students", students);
        request.getRequestDispatcher("/WEB-INF/pages/students.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {}
}
