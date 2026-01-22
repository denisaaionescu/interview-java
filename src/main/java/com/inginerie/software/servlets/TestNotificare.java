package com.inginerie.software.servlets;

import com.inginerie.software.endpoints.AdminNotificationEndpoint;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/test-notificare")
public class TestNotificare extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        // Trimitem mesajul
        AdminNotificationEndpoint.broadcast("TEST: Salut! Asta este o notificare de probă la ora " + java.time.LocalTime.now());

        // Răspundem în pagină ca să știi că s-a executat
        resp.getWriter().write("Notificare trimisa! Verifica tab-ul cu Admin Dashboard.");
    }
}