package com.inginerie.software.servlets;

import com.inginerie.software.common.FileDto;
import com.inginerie.software.ejb.StudentBean;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.logging.Logger;

@WebServlet(name = "UserPhoto", value = "/UserPhoto")
public class UserPhoto extends HttpServlet {

    private static final Logger LOG = Logger.getLogger(UserPhoto.class.getName());

    @Inject
    private StudentBean studentBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        String idParam = request.getParameter("id");
        FileDto photo = null;

        // Try to get photo by ID if parameter is provided and not empty
        if (idParam != null && !idParam.isEmpty()) {
            try {
                Long fileId = Long.parseLong(idParam);
                photo = studentBean.getFileById(fileId);
                LOG.info("Retrieved photo by ID: " + fileId);
            } catch (NumberFormatException e) {
                LOG.warning("Invalid file ID format: " + idParam);
            }
        }

        // If no photo found by ID (or no ID provided), try to get by email
        if (photo == null && request.getUserPrincipal() != null) {
            String userEmail = request.getUserPrincipal().getName();
            LOG.info("Attempting to retrieve photo by email: " + userEmail);
            photo = studentBean.findPhotoByEmail(userEmail);
        }

        if (photo != null) {
            response.setContentType(photo.getFileType());
            response.setContentLength(photo.getContent().length);
            response.getOutputStream().write(photo.getContent());
        } else {
            // Return 404 instead of 400 when no photo is found
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Photo not found");
        }
    }
}
