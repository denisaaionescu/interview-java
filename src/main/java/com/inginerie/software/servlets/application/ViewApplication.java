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
        Long applicationId = Long.parseLong(request.getParameter("id"));
        ApplicationViewDto applicationViewDto = applicationBean.findApplicationById(applicationId);

        if (applicationViewDto == null) {
            // application not found
            response.sendRedirect(request.getContextPath() + "/Applications");
            return;
        }

        // Guard against missing student to avoid NPE
        if (applicationViewDto.getStudent() == null) {
            // log and handle gracefully
            System.err.println("Application " + applicationId + " has no student associated.");
            request.setAttribute("error", "Application data incomplete (no student).");
            request.setAttribute("application", applicationViewDto);
            request.getRequestDispatcher("/WEB-INF/pages/viewApplication.jsp").forward(request, response);
            return;
        }

        String positionTitle = applicationViewDto.getPositionTitle();
        PositionProfileDto positionProfileDto = positionBean.findPositionByTitle(positionTitle);

        UserProfileDto user = userBean.findUserById(applicationViewDto.getStudent().getId());

        request.setAttribute("user", user);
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
