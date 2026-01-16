package com.inginerie.software.servlets;

import com.inginerie.software.common.PositionDetailsDto;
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
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.logging.Logger;

@WebServlet(name = "Internships", value = "/Internships")
public class Internships extends HttpServlet {

    private static final Logger LOG = Logger.getLogger(Internships.class.getName());
    private static final int PAGE_SIZE = 10;
    private static final int DEFAULT_PAGE = 1;
    private static final int MIN_PAGE = 1;

    @Inject
    private PositionBean positionBean;

    @Inject
    private UserBean userBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int pageSize = PAGE_SIZE;
        int currentPage = DEFAULT_PAGE;

        String pageParam = request.getParameter("page");
        if (pageParam != null && !pageParam.isEmpty()) {
            try {
                currentPage = Integer.parseInt(pageParam);
                if (currentPage < MIN_PAGE) {
                    currentPage = DEFAULT_PAGE;
                }
            } catch (NumberFormatException e) {
                currentPage = DEFAULT_PAGE;
            }
        }

        // Get all positions from database
        List<PositionDetailsDto> allInternships = positionBean.findAllPositionsDetails();

        // Filter based on user role
        String userEmail = request.getUserPrincipal() != null ? request.getUserPrincipal().getName() : null;
        List<PositionDetailsDto> filteredInternships = filterInternshipsByRole(allInternships, request, userEmail);

        // Sort: PENDING first, then others by deadline
        List<PositionDetailsDto> pendingInternships = new ArrayList<>();
        List<PositionDetailsDto> otherInternships = new ArrayList<>();

        for (PositionDetailsDto internship : filteredInternships) {
            if (internship.getStatus() == Status.PENDING) {
                pendingInternships.add(internship);
            } else {
                otherInternships.add(internship);
            }
        }

        // Sort each list by deadline (nulls last)
        pendingInternships.sort((a, b) -> {
            if (a.getApplicationDeadline() == null && b.getApplicationDeadline() == null) return 0;
            if (a.getApplicationDeadline() == null) return 1;
            if (b.getApplicationDeadline() == null) return -1;
            return a.getApplicationDeadline().compareTo(b.getApplicationDeadline());
        });

        otherInternships.sort((a, b) -> {
            if (a.getApplicationDeadline() == null && b.getApplicationDeadline() == null) return 0;
            if (a.getApplicationDeadline() == null) return 1;
            if (b.getApplicationDeadline() == null) return -1;
            return a.getApplicationDeadline().compareTo(b.getApplicationDeadline());
        });

        // Combine: PENDING first, then others
        List<PositionDetailsDto> sortedInternships = new ArrayList<>();
        sortedInternships.addAll(pendingInternships);
        sortedInternships.addAll(otherInternships);

        filteredInternships = sortedInternships;

        // Extract unique company names for filtering
        Set<String> companiesNamesSet = new TreeSet<>();
        for (PositionDetailsDto internship : filteredInternships) {
            if (internship.getCompanyName() != null && !internship.getCompanyName().isEmpty()) {
                companiesNamesSet.add(internship.getCompanyName());
            }
        }
        List<String> companiesNames = new ArrayList<>(companiesNamesSet);

        // Calculate pagination
        int totalInternships = filteredInternships.size();
        int totalPages = (int) Math.ceil((double) totalInternships / pageSize);

        if (currentPage > totalPages && totalPages > 0) {
            currentPage = totalPages;
        }

        // Get paginated subset
        int startIndex = (currentPage - 1) * pageSize;
        int endIndex = Math.min(startIndex + pageSize, totalInternships);
        List<PositionDetailsDto> paginatedInternships = filteredInternships.subList(startIndex, endIndex);

        // Set attributes for JSP
        request.setAttribute("currentPage", currentPage);
        request.setAttribute("totalPages", totalPages);
        request.setAttribute("internships", paginatedInternships);
        request.setAttribute("companiesNames", companiesNames);

        request.getRequestDispatcher("WEB-INF/pages/internships.jsp").forward(request, response);
    }

    /**
     * Filter internships based on user role:
     * - DEPARTMENT_REPRESENTATIVE: all internships
     * - STUDENT: only APPROVED internships
     * - COMPANY_REPRESENTATIVE: only their own internships
     */
    private List<PositionDetailsDto> filterInternshipsByRole(List<PositionDetailsDto> internships,
                                                              HttpServletRequest request,
                                                              String userEmail) {
        List<PositionDetailsDto> filtered = new ArrayList<>();

        if (request.isUserInRole("DEPARTMENT_REPRESENTATIVE") || request.isUserInRole("ADMIN")) {
            // Department representatives and admins see all internships
            return new ArrayList<>(internships);
        } else if (request.isUserInRole("STUDENT")) {
            // Students see only approved internships
            for (PositionDetailsDto internship : internships) {
                if (internship.getStatus() == Status.APPROVED) {
                    filtered.add(internship);
                }
            }
        } else if (request.isUserInRole("COMPANY_REPRESENTATIVE")) {
            // Company representatives see only their own internships
            if (userEmail != null) {
                Long userId = userBean.getUserIdByEmail(userEmail);
                for (PositionDetailsDto internship : internships) {
                    // Check if this internship belongs to the current company
                    if (internship.getUserId() != null && internship.getUserId().equals(userId)) {
                        filtered.add(internship);
                    }
                }
            }
        }

        return filtered;
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        try {
            if ("delete".equals(action)) {
                String[] internshipIds = request.getParameterValues("selectedInternshipIds");

                if (internshipIds != null && internshipIds.length > 0) {
                    for (String internshipIdStr : internshipIds) {
                        try {
                            Long internshipId = Long.parseLong(internshipIdStr);
                            positionBean.deletePosition(internshipId);
                        } catch (NumberFormatException e) {
                            LOG.warning("Invalid internship ID format: " + internshipIdStr);
                        } catch (Exception e) {
                            LOG.severe("Failed to delete internship " + internshipIdStr + ": " + e.getMessage());
                        }
                    }
                }
            } else if (action != null) {
                LOG.warning("Unknown action: " + action);
            }

        } catch (Exception ex) {
            LOG.severe("Error in doPost: " + ex.getMessage());
        }

        response.sendRedirect(request.getContextPath() + "/Internships");
    }
}


