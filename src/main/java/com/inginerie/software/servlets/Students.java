package com.inginerie.software.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import com.inginerie.software.common.Student;

@WebServlet(name = "Students", value = "/Students")
public class Students extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request,  HttpServletResponse response)
        throws ServletException, IOException {
//        TODO
//        students should be a list with data for all students
        List<Student> students = new ArrayList<>();
        students.add(new Student(1, "John", "Marcel", "johnutz@gmail.com", "Computer Science", true));
        students.add(new Student(2, "Alice", "Johnson", "johnsonAlice23@gmail.com", "Mathematics", false));
        students.add(new Student(3, "Bob", "Smith", "bobbobobobo@gmail.com", "Physics", false));
        request.setAttribute("students", students);
        request.getRequestDispatcher("/WEB-INF/pages/students.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {}
}
