package com.inginerie.software.servlets.internship;

import com.inginerie.software.common.Status;
import com.inginerie.software.common.position.PositionViewDto;
import com.inginerie.software.ejb.PositionBean;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.logging.Logger;

@WebServlet(name = "ViewInternship", value = "/ViewInternship")
public class ViewInternship extends HttpServlet {

    private static final Logger LOG = Logger.getLogger(ViewInternship.class.getName());

    @Inject
    private PositionBean positionBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idParam = request.getParameter("id");

        if (idParam == null || idParam.isEmpty()) {
            LOG.warning("No internship ID provided");
            return;
        }

        Long internshipId = Long.parseLong(idParam);
        LOG.info("Fetching internship details for ID: " + internshipId);

        PositionViewDto internship = positionBean.getViewInternshipDetails(internshipId);

        if (internship == null) {
            LOG.warning("Internship not found with ID: " + internshipId);
            return;
        }

        request.setAttribute("internship", internship);
        request.getRequestDispatcher("/WEB-INF/pages/viewInternship.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        String positionIdParam = request.getParameter("positionId");

        if (("approve".equals(action) || "reject".equals(action)) && positionIdParam != null && !positionIdParam.isEmpty()) {
            try {
                Long positionId = Long.parseLong(positionIdParam);
                Status newStatus = "approve".equals(action) ? Status.APPROVED : Status.REJECTED;

                positionBean.updatePositionStatus(positionId, newStatus);
                LOG.info("Position " + positionId + " status changed to " + newStatus);

                response.sendRedirect(request.getContextPath() + "/ViewInternship?id=" + positionId);
                return;
            } catch (NumberFormatException e) {
                LOG.warning("Invalid position ID format: " + positionIdParam);
            } catch (Exception e) {
                LOG.severe("Error updating position status: " + e.getMessage());
            }
        }

        response.sendRedirect(request.getContextPath() + "/Internships");
    }
}
