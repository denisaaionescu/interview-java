package com.inginerie.software.servlets.profile;

import com.inginerie.software.common.Status;
import com.inginerie.software.common.student.StudentEditProfileDto;
import com.inginerie.software.ejb.UserBean;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "ApproveRejectProfile", value = "/ApproveRejectProfile")
public class ApproveRejectProfile extends HttpServlet {

    @Inject
    UserBean userBean;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {

        String userIdParam = request.getParameter("userId");
        String action = request.getParameter("action");
        Long userId = Long.parseLong(userIdParam);

        try {
            Status newStatus = "approve".equals(action) ? Status.APPROVED : Status.REJECTED;
            userBean.updateUserStatus(userId, newStatus);

        } catch (Exception e) {
            request.getSession().setAttribute("message", "Error: " + e.getMessage());
        }
        response.sendRedirect(request.getContextPath() + "/Profile?id=" + userId);
    }
}
