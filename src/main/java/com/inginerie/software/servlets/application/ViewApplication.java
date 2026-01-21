package com.inginerie.software.servlets.application;

import com.inginerie.software.common.application.ApplicationViewDto;
import com.inginerie.software.common.position.PositionProfileDto;
import com.inginerie.software.common.user.UserProfileDto;
import com.inginerie.software.ejb.ApplicationBean;
import com.inginerie.software.ejb.PositionBean;
import com.inginerie.software.ejb.UserBean;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "ViewApplication", value = "/ViewApplication")
public class ViewApplication extends HttpServlet {
    @Inject
    UserBean userBean;

    @Inject
    ApplicationBean applicationBean;

    @Inject
    PositionBean positionBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
//        TODO
//        Long applicationId = Long.parseLong(request.getParameter("id"));
//        This method should retrieve application details based on the application ID
//        ApplicationDto application = ApplicationBean.getApplicationDetails(applicationId);
//        This method should retrieve user information associated with the application
//        If the user is a company representative viewing the application comany profile should be retrieved
//        If the user is a student viewing their own application student profile should be retrieved
//        UserDto userProfile = UserBean.getUserProfile();

//        MOCK DATA

        Long applicationId = Long.parseLong(request.getParameter("id"));
        ApplicationViewDto applicationViewDto = applicationBean.findApplicationById(applicationId);

        String positionTitle = applicationViewDto.getPositionTitle();

//        PositionProfileDto positionProfileDto = positionBean.findPositionByTitle(positionTitle);
////        TODO
//        UserProfileDto user = userBean.findUserById(applicationViewDto.getStudent().getId());
//        UserDto user = userBean.findUserById(positionDto.getUserId());


//        Date date = new Date();
//        List<MessageDto> messages = new ArrayList<>();
//        messages.add(new MessageDto(1L, 2L, "Hello, I would like to know more about the internship.", date));
//        messages.add(new MessageDto(2L, 1L, "Sure, what would you like to know?", date));
//        messages.add(new MessageDto(1L, 2L, "What are the working hours?", date));
//        messages.add(new MessageDto(2L, 1L, "The working hours are flexible, typically 9 AM to 5 PM.", date));
//        messages.add(new MessageDto(1L, 2L, "Thank you for the information!", date));

//        FileDto cvFile = new FileDto(1L, "resume.pdf", "application/pdf", new byte[]{0x25, 0x50, 0x44, 0x46}); // PDF file header bytes
//
//        StudentDto student = new StudentDto(1L, 2, "Description about the student, some skills, whatever", "Computer Science", null, cvFile, null);
////        ApplicationDto application = new ApplicationDto(1L, "Software Engineer Intern", Status.PENDING, null, null, date, student, messages);
//
//        UserDto userProfile = new UserDto(1L, "Mircea", "Popescu", "mirceaPopescu@gmail.com", null, new CompanyProfileDto(1L, "Google", "www.google.com", "Domeniu", null));

//        request.setAttribute("user", user);
        request.setAttribute("application", applicationViewDto);
        request.getRequestDispatcher("/WEB-INF/pages/viewApplication.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
//        TODO: logic to handle accept or reject application
        Long applicationId = Long.parseLong(request.getParameter("applicationId"));
        response.sendRedirect("ViewApplication?id=" + applicationId);
    }
}
