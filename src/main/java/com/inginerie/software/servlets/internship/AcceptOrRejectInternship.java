package com.inginerie.software.servlets.internship;

import com.inginerie.software.common.Status;
import com.inginerie.software.ejb.PositionBean;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "AcceptOrRejectInternship", value = "/AcceptOrRejectInternship")
public class AcceptOrRejectInternship extends HttpServlet {

    @Inject
    PositionBean positionBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {}

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        String positionId = request.getParameter("positionId");

        if (action != null && positionId != null) {
            try {
                Long posId = Long.parseLong(positionId);
                if (action.equals("approve")) {
                    positionBean.updatePositionStatus(posId, Status.APPROVED);
                    request.getSession().setAttribute("message", "INFO: Successfully approved the internship.");
                } else if (action.equals("reject")) {
                    positionBean.updatePositionStatus(posId, Status.REJECTED);
                    request.getSession().setAttribute("message", "INFO: Successfully rejected the internship.");
                }
            } catch (NumberFormatException e) {
                throw new RuntimeException(e);
            }
        }

        response.sendRedirect(request.getContextPath() + "/ViewInternship?id=" + positionId);
    }
}
