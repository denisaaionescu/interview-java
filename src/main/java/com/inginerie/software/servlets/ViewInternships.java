package com.inginerie.software.servlets;

import com.inginerie.software.common.company.CompanyListViewDto;
import com.inginerie.software.common.position.PositionListViewDto;
import com.inginerie.software.common.position.PositionTableDto;
import com.inginerie.software.common.Status;
import com.inginerie.software.ejb.PositionBean;
import com.inginerie.software.ejb.UserBean;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

import java.util.logging.Logger;

@WebServlet(name = "ViewInternships", value = "/ViewInternships")
public class ViewInternships extends HttpServlet {

    private static final Logger LOG = Logger.getLogger(ViewInternships.class.getName());

    private static final int POSITIONS_ON_PAGE = 10;
    private static final int FIRST_PAGE = 1;

    @Inject
    private PositionBean positionBean;

    @Inject
    private UserBean userBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String page = request.getParameter("page");
        int currentPage = FIRST_PAGE;

        if (page != null && !page.isEmpty()) {
            try {
                currentPage = Integer.parseInt(page);
            } catch (NumberFormatException e) {
                currentPage = FIRST_PAGE;
            }
        }

        Long companyUserId = null;

        if (request.isUserInRole("COMPANY_REPRESENTATIVE")) {
            String userEmail = request.getRemoteUser();
            if (userEmail != null) {
                companyUserId = userBean.getUserIdByEmail(userEmail);
            }
        }

        PositionListViewDto positionListView = positionBean.getPositionListView(FIRST_PAGE, POSITIONS_ON_PAGE, currentPage, companyUserId);

        request.setAttribute("positionListView", positionListView);
        request.getRequestDispatcher("/WEB-INF/pages/internships.jsp").forward(request, response);
    }

//    /**
//     * Filter internships based on user role:
//     * - DEPARTMENT_REPRESENTATIVE: all internships
//     * - STUDENT: only APPROVED internships
//     * - COMPANY_REPRESENTATIVE: only their own internships
//     */
//    private List<PositionTableDto> filterInternshipsByRole(List<PositionTableDto> internships,
//                                                           HttpServletRequest request,
//                                                           String userEmail) {
//        List<PositionTableDto> filtered = new ArrayList<>();
//
//        if (request.isUserInRole("DEPARTMENT_REPRESENTATIVE") || request.isUserInRole("ADMIN")) {
//            // Department representatives and admins see all internships
//            return new ArrayList<>(internships);
//        } else if (request.isUserInRole("STUDENT")) {
//            // Students see only approved internships
//            for (PositionTableDto internship : internships) {
//                if (internship.getStatus() == Status.APPROVED) {
//                    filtered.add(internship);
//                }
//            }
//        } else if (request.isUserInRole("COMPANY_REPRESENTATIVE")) {
//            // Company representatives see only their own internships
//            if (userEmail != null) {
//                Long userId = userBean.getUserIdByEmail(userEmail);
//                for (PositionTableDto internship : internships) {
//                    // Check if this internship belongs to the current company
//                 TODO
//
//                }
//            }
//        }
//
//        return filtered;
//    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    }
}


