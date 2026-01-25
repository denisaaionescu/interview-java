package com.inginerie.software.servlets.profile;

import com.inginerie.software.common.*;
import com.inginerie.software.ejb.*;
import com.inginerie.software.entities.Student;
import com.inginerie.software.entities.User;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Logger;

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

        ProfileDto profileDto = profileBean.getProfileDto(userEmail, userIdParam);

        request.setAttribute("profileDto", profileDto);
        request.getRequestDispatcher("/WEB-INF/pages/profile.jsp").forward(request, response);
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    }
}