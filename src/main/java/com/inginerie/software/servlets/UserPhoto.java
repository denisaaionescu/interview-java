package com.inginerie.software.servlets;

import com.inginerie.software.common.FileDto;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "UserPhoto", value = "/UserPhoto")
public class UserPhoto extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
//        TODO: Implement user photo retrieval
//        FileDto photo = StudentBean.getPhotoByStudentId(
//            Integer.parseInt(request.getParameter("id"))
//        );
        FileDto photo = new FileDto(1L, "image/png","photo.png", new byte[]{});
        if (photo != null) {
            response.setContentType(photo.getFileType());
            response.setContentLength(photo.getContent().length);
            response.getOutputStream().write(photo.getContent());
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }
}
