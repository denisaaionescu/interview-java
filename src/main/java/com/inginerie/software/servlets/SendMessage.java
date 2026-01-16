package com.inginerie.software.servlets;

import com.inginerie.software.ejb.MessageBean;
import com.inginerie.software.ejb.UserBean;
import com.inginerie.software.entities.Application;
import com.inginerie.software.entities.Message;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Date;

@WebServlet(name = "SendMessage", value = "/SendMessage")
public class SendMessage extends HttpServlet {

    @Inject
    MessageBean messageBean;

    @Inject
    UserBean userBean;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            Long applicationId = Long.parseLong(request.getParameter("applicationId"));
            String content = request.getParameter("messageContent");

            Long userID = userBean.getUserIdByEmail(request.getUserPrincipal().getName());
            Date date = new Date();

            messageBean.createMessage(content, date, userID, applicationId);

            response.sendRedirect(request.getContextPath() + "/viewApplication?id=" + applicationId);

        } catch (NumberFormatException | NullPointerException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid Application ID");
        }
    }
}
