package com.inginerie.software.ejb;

import com.inginerie.software.common.*;
import com.inginerie.software.common.application.ApplicationPositionViewDto;
import com.inginerie.software.common.company.CompanyPositionViewDto;
import com.inginerie.software.common.pagination.ItemsPerPage;
import com.inginerie.software.common.pagination.Pagination;
import com.inginerie.software.common.position.PositionListViewDto;
import com.inginerie.software.common.position.PositionProfileDto;
import com.inginerie.software.common.position.PositionTableDto;
import com.inginerie.software.common.position.PositionViewDto;
import com.inginerie.software.common.position.*;
import com.inginerie.software.entities.*;
import jakarta.ejb.EJBException;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.logging.Logger;

@Stateless
public class PositionBean {
    private static final Logger LOG = Logger.getLogger(PositionBean.class.getName());

    @Inject
    HelperBean helperBean;

    @PersistenceContext
    EntityManager entityManager;

    @Inject
    SettingBean settingBean;

    @Inject
    RoleBean roleBean;

    public List<PositionProfileDto> findAllPositions() {
        try {
            TypedQuery<Position> query = entityManager.createQuery(
                    "SELECT p FROM Position p", Position.class);
            List<Position> positions = query.getResultList();
            return copyPositionsToDto(positions);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public PositionProfileDto findPositionById(Long id) {
        try {
            Position p = entityManager.find(Position.class, id);
            if (p == null) return null;
            return new PositionProfileDto(
                    p.getId(),
                    p.getTitle(),
                    null,
                    p.getStatus()
            );
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public Position findPositionEntityById(Long id) {
        LOG.info("findPositionEntityById - id: " + id);
        try {
            return entityManager.find(Position.class, id);
        } catch (Exception ex) {
            LOG.severe("Error finding position entity by ID " + id + ": " + ex.getMessage());
            throw new EJBException(ex);
        }
    }

    public List<PositionProfileDto> copyPositionsToDto(List<Position> positions) {
        List<PositionProfileDto> dtos = new ArrayList<>();
        for (Position p : positions) {
            dtos.add(new PositionProfileDto(
                    p.getId(),
                    p.getTitle(),
                    null,
                    p.getStatus()
            ));
        }
        return dtos;
    }

    public void createPosition(String title, String description,
                               String requirements, Integer availableSlots, Date applicationDeadline, Long userId, Status status) {
        try {

            //final deadline check
            if(applicationDeadline.after(settingBean.getFinalDeadlineSetting())){
                throw new Exception("Application deadline cannot be before final deadline: " + settingBean.getFinalDeadlineSetting());
            }
            Position position = new Position();
            position.setStatus(status);
            position.setTitle(title);
            position.setDescription(description);
            position.setRequirements(requirements);
            position.setAvailableSlots(availableSlots);
            position.setApplicationDeadline(applicationDeadline);

            User user = entityManager.find(User.class, userId);
            position.setUser(user);
            user.getPositions().add(position);

            entityManager.persist(position);

        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public void updatePosition(Long positionId, Status status, String title, String description,
                               String requirements, Integer availableSlots, Date applicationDeadline,
                               List<Long> applicationIds, Long userId) {
        try {
            Position position = entityManager.find(Position.class, positionId);
            if (position == null) {
                throw new EJBException("Position not found with ID: " + positionId);
            }

            position.setStatus(status);
            position.setTitle(title);
            position.setDescription(description);
            position.setRequirements(requirements);
            if (availableSlots != null) {
                position.setAvailableSlots(availableSlots);
            }
            position.setApplicationDeadline(applicationDeadline);

            if (applicationIds != null) {
                List<Application> apps = new ArrayList<>();
                for (Long appId : applicationIds) {
                    Application app = entityManager.find(Application.class, appId);
                    if (app != null) {
                        apps.add(app);
                    }
                }
                position.setApplications(apps);
            }

            if (userId != null) {
                User user = entityManager.find(User.class, userId);
                position.setUser(user);
            } else {
                position.setUser(null);
            }

            entityManager.merge(position);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public void deletePosition(Long positionId) {
        LOG.info("Deleting position with ID: " + positionId);
        try {
            Position position = entityManager.find(Position.class, positionId);

            if (position != null) {
                if (position.getUser() != null) {
                    position.getUser().getPositions().remove(position);
                }

                if (position.getApplications() != null) {
                    for (Application app : position.getApplications()) {
                        if (app.getStudent() != null) {
                            app.getStudent().getApplications().remove(app);
                        }
                    }
                }

                entityManager.remove(position);

                entityManager.flush();

                LOG.info("Successfully deleted position " + positionId);
            } else {
                LOG.warning("Position not found with ID: " + positionId);
            }
        } catch (Exception ex) {
            LOG.severe("Error deleting position " + positionId + ": " + ex.getMessage());
            throw new EJBException(ex);
        }
    }

    public List<PositionProfileDto> getAvailableFacultyPositions() {
        LOG.info("getFacultyPositions");
        try {
            TypedQuery<Position> query = entityManager.createQuery(
                    "SELECT p FROM Position p ORDER BY p.applicationDeadline",
                    Position.class);
            List<Position> positions = query.getResultList();

            TypedQuery<Role> roleQuery = entityManager.createQuery(
                    "SELECT r FROM Role r WHERE r.roleName = :roleName", Role.class);
            roleQuery.setParameter("roleName", "DEPARTMENT_REPRESENTATIVE");
            Role deptRepRole = roleQuery.getSingleResult();

            List<PositionProfileDto> departmentPositions = new ArrayList<>();

            for (Position p : positions) {
                LOG.info("Position ID: " + p.getId() + ", Title: " + p.getTitle());

                if (p.getUser().getEmail().equals(deptRepRole.getUserEmail()) && p.getAvailableSlots()>0) {
                    departmentPositions.add(new PositionProfileDto(
                            p.getId(),
                            p.getTitle(),
                            p.getApplicationDeadline(),
                            p.getStatus()
                    ));
                }
            }
            return departmentPositions;
        } catch (Exception ex) {
            LOG.severe("Error finding faculty positions: " + ex.getMessage());
            throw new EJBException(ex);
        }
    }

    public PositionProfileDto findPositionByTitle(String title) {
        try {
            TypedQuery<Position> query = entityManager.createQuery(
                    "SELECT p FROM Position p WHERE p.title = :title", Position.class);
            query.setParameter("title", title);
            List<Position> positions = query.getResultList();
            if (positions.isEmpty()) {
                return null;
            }
            Position p = positions.get(0);
            return new PositionProfileDto(
                    p.getId(),
                    p.getTitle(),
                    null,
                    p.getStatus()
            );
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }
//        TODO
//    public List<InternshipDetailsDto> findInternshipsForUser(Long userId, String role) {
//        try {
//            List<Object[]> rows;
//
//            if ("DEPARTMENT_REPRESENTATIVE".equals(role)) {
//                rows = entityManager.createQuery("""
//                            SELECT DISTINCT p, cp.name
//                            FROM Position p
//                            JOIN p.applications a
//                            JOIN a.student s
//                            JOIN s.companyProfile cp
//                        """, Object[].class).getResultList();
//            } else if ("STUDENT".equals(role)) {
//
//                rows = entityManager.createQuery("""
//                                    SELECT DISTINCT p, cp.name
//                                    FROM Position p
//                                    JOIN p.applications a
//                                    JOIN a.student s
//                                    JOIN s.companyProfile cp
//                                    WHERE p.status = :status
//                                """, Object[].class)
//                        .setParameter("status", Status.APPROVED.name())
//                        .getResultList();
//
//            } else if ("COMPANY_REPRESENTATIVE".equals(role)) {
//
//                rows = entityManager.createQuery("""
//                                    SELECT DISTINCT p, cp.name
//                                    FROM Position p
//                                    JOIN p.applications a
//                                    JOIN a.student s
//                                    JOIN s.companyProfile cp
//                                    WHERE cp.id = (
//                                        SELECT u2.companyProfile.id
//                                        FROM User u2
//                                        WHERE u2.id = :uid
//                                    )
//                                """, Object[].class)
//                        .setParameter("uid", userId)
//                        .getResultList();
//
//            } else {
//                return new ArrayList<>();
//            }
//
//            return copyRowsToInternshipDetails(rows);
//
//        } catch (Exception ex) {
//            throw new EJBException(ex);
//        }
//    }


    private List<PositionTableDto> copyPositionsToDtoDetails(List<Position> positions) {
        List<PositionTableDto> dtos = new ArrayList<>();
        for (Position p : positions) {
            String companyName = "In-Faculty Position";
            Long userId = null;

            if (p.getUser() != null) {
                userId = p.getUser().getId();
                if (p.getUser().getCompanyProfile() != null) {
                    companyName = p.getUser().getCompanyProfile().getName();
                }
            }

            PositionTableDto dto = new PositionTableDto(
                    p.getId(),
                    p.getTitle(),
                    companyName,
                    p.getApplicationDeadline(),
                    p.getStatus()
            );
            dtos.add(dto);
        }
        return dtos;
    }

    public List<PositionTableDto> findAllPositionsDetails() {
        LOG.info("findAllPositionsDetails");
        try {
            TypedQuery<Position> query = entityManager.createQuery(
                    "SELECT p FROM Position p ORDER BY p.applicationDeadline",
                    Position.class);
            List<Position> positions = query.getResultList();
            return copyPositionsToDtoDetails(positions);
        } catch (Exception ex) {
            LOG.severe("Error finding all positions details: " + ex.getMessage());
            throw new EJBException(ex);
        }
    }

    //======================Used in ViewInternship servlet========================//
    public PositionViewDto getViewInternshipDetails(Long positionId, Long currentUserId, String userRole) {
        LOG.info("dagetViewInternshipDetails - positionId: " + positionId + ", userId: " + currentUserId + ", role: " + userRole);
        try {
            Position position = entityManager.find(Position.class, positionId);
            if (position == null) {
                return null;
            }

            List<Application> applications = fetchApplicationsForPosition(positionId, currentUserId, userRole);
            List<ApplicationPositionViewDto> applicationDtos = convertApplicationsToDto(applications);
            CompanyPositionViewDto companyDto = createCompanyDto(position);

            return new PositionViewDto(
                    position.getId(),
                    position.getTitle(),
                    position.getDescription(),
                    position.getRequirements(),
                    position.getApplicationDeadline(),
                    position.getAvailableSlots(),
                    position.getStatus(),
                    applicationDtos,
                    companyDto
            );
        } catch (Exception ex) {
            LOG.severe("Error getting view internship details for position ID " + positionId + ": " + ex.getMessage());
            throw new EJBException(ex);
        }
    }

    private List<Application> fetchApplicationsForPosition(Long positionId, Long currentUserId, String userRole) {
        StringBuilder queryStr = new StringBuilder(
                "SELECT a FROM Application a JOIN FETCH a.student WHERE a.position.id = :positionId");

        if ("STUDENT".equalsIgnoreCase(userRole)) {
            queryStr.append(" AND a.student.id = :studentId");
        }

        queryStr.append(" ORDER BY a.applicationDate");

        TypedQuery<Application> query = entityManager.createQuery(queryStr.toString(), Application.class);
        query.setParameter("positionId", positionId);

        if ("STUDENT".equalsIgnoreCase(userRole)) {
            query.setParameter("studentId", currentUserId);
        }

        return query.getResultList();
    }

    private List<ApplicationPositionViewDto> convertApplicationsToDto(List<Application> applications) {
        List<ApplicationPositionViewDto> dtos = new ArrayList<>();
        for (Application app : applications) {
            String applicantName = app.getStudent().getFirstName() + " " + app.getStudent().getLastName();
            dtos.add(new ApplicationPositionViewDto(
                    app.getId(),
                    applicantName,
                    app.getApplicationDate(),
                    app.getStatus()
            ));
        }
        return dtos;
    }

    private CompanyPositionViewDto createCompanyDto(Position position) {
        if (position.getUser() == null) {
            return null;
        }

        User user = position.getUser();
        String companyName = user.getCompanyProfile() != null
                ? user.getCompanyProfile().getName()
                : "Created by Admin";

        return new CompanyPositionViewDto(
                user.getId(),
                companyName,
                user.getFirstName(),
                user.getLastName(),
                user.getEmail()
        );
    }

    //==========================================================================//

    /**
     * Update position status (for approve/reject internships)
     */
    public void updatePositionStatus(Long positionId, Status status) {
        LOG.info("Updating position status - positionId: " + positionId + ", status: " + status);
        try {
            Position position = entityManager.find(Position.class, positionId);
            if (position == null) {
                LOG.warning("Position not found with ID: " + positionId);
                throw new EJBException("Position not found with ID: " + positionId);
            }

            position.setStatus(status);
            entityManager.merge(position);
            LOG.info("Successfully updated position " + positionId + " status to " + status);
        } catch (Exception ex) {
            LOG.severe("Error updating position status: " + ex.getMessage());
            throw new EJBException(ex);
        }
    }

    public List<PositionTableDto> getSortedPositionList(Long companyUserId) {
        LOG.info("getSortedPositionList - companyUserId: " + companyUserId);
        List<PositionTableDto> positions = new ArrayList<>();
        try {
            TypedQuery<Position> typedQuery = entityManager.createQuery(
                    "SELECT DISTINCT p FROM Position p " +
                            "LEFT JOIN FETCH p.user u " +
                            "LEFT JOIN FETCH u.companyProfile " +
                            (companyUserId != null ? "WHERE p.user.id = :userId " : "") +
                            "ORDER BY p.status, p.applicationDeadline",
                    Position.class
            );

            if (companyUserId != null) {
                typedQuery.setParameter("userId", companyUserId);
            }

            List<Position> positionsFromDB = typedQuery.getResultList();

            for (Position p : positionsFromDB) {
                CompanyProfile cp = p.getUser().getCompanyProfile();
                String companyName = (cp != null) ? cp.getName() : "Created by Admin";

                PositionTableDto positionTableDto = new PositionTableDto(
                        p.getId(),
                        p.getTitle(),
                        companyName,
                        p.getApplicationDeadline(),
                        p.getStatus()
                );
                positions.add(positionTableDto);
            }

        } catch (Exception ex) {
            LOG.severe("Error in getSortedPositionList: " + ex.getMessage());
            ex.printStackTrace();
            throw new EJBException(ex);
        }
        return positions;
    }

    private int getTotalNumberOfPages(int positionsOnPage, Long companyUserId) {
        try {
            TypedQuery<Long> typedQuery = entityManager.createQuery("SELECT COUNT(p) FROM Position p " +
                    (companyUserId != null ? "WHERE p.user.id = :userId" : ""), Long.class);

            if (companyUserId != null) {
                typedQuery.setParameter("userId", companyUserId);
            }

            long count = typedQuery.getSingleResult();
            return (int) Math.ceil((double) count / positionsOnPage);
        } catch (Exception e) {
            return 0;
        }
    }

    public PositionListViewDto getPositionListView(int currentPage, Long companyUserId, String searchValue, String userEmail) {

//        get
        List<PositionTableDto> positions = getSortedPositionList(companyUserId);

//        filter
        List<String> fieldsToSearch = List.of("title");
        List<PositionTableDto> filteredPositions = helperBean.getFilteredList(positions, fieldsToSearch, searchValue);

//        filter by role
        String userRole = roleBean.getRoleByEmail(userEmail);
        List<PositionTableDto> positionsFilteredByRole = filterPositionsByRole(filteredPositions, userRole);

//        paginate
        List<PositionTableDto> paginatedPositions = helperBean.getPaginatedList(positionsFilteredByRole, currentPage, ItemsPerPage.POSITIONS_ON_PAGE);

        return new PositionListViewDto(
                paginatedPositions,
                new Pagination(
                        currentPage,
                        helperBean.calculateTotalPages(positionsFilteredByRole.size(), ItemsPerPage.POSITIONS_ON_PAGE)
                )
        );
    }

    public List<PositionTableDto> filterPositionsByRole (List<PositionTableDto> positions, String userRole) {
//      filter by company role is already done in function - getSortedPositionList
        if (userRole.equals("ADMIN") || userRole.equals("DEPARTMENT_REPRESENTATIVE") || userRole.equals("COMPANY_REPRESENTATIVE")) {
            return positions;
        }

        List<PositionTableDto> filteredPositions = new ArrayList<>();

        for (PositionTableDto position : positions) {
//          students can see only approved positions
            if (userRole.equals("STUDENT")) {
                if (position.getStatus() == Status.APPROVED) {
                    filteredPositions.add(position);
                }
            }
        }

        return filteredPositions;
    }

    public boolean hasAvailableSlots(Long internshipId) {
        try {
            Position position = entityManager.find(Position.class, internshipId);
            if (position == null) {
                throw new EJBException("Position not found with ID: " + internshipId);
            }
            return position.getAvailableSlots() > 0;
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public PositionEditDto getPositionForEdit(Long positionId, Long currentUserId, boolean isCompany) {
        try {
            Position p = entityManager.find(Position.class, positionId);
            if (p == null) {
                return null;
            }

            if (isCompany && !p.getUser().getId().equals(currentUserId)) {
                return null;
            }

            return new PositionEditDto(
                    p.getId(),
                    p.getTitle(),
                    p.getDescription(),
                    p.getRequirements(),
                    p.getAvailableSlots(),
                    p.getApplicationDeadline()
            );
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public void updatePositionProfile(Long positionId, String title, String description,
                                      String requirements, Integer slots, Date deadline,
                                      Long currentUserId, boolean isCompany) {
        try {
            Position position = entityManager.find(Position.class, positionId);
            if (position == null) {
                throw new EJBException("Position not found");
            }

            if (isCompany && !position.getUser().getId().equals(currentUserId)) {
                throw new SecurityException("Access denied: You cannot edit this position.");
            }

            if (deadline != null && !deadline.equals(position.getApplicationDeadline())) {
                if (deadline.after(settingBean.getFinalDeadlineSetting())) {
                    throw new EJBException("Application deadline cannot be after the final deadline.");
                }
            }

            position.setTitle(title);
            position.setDescription(description);
            position.setRequirements(requirements);
            position.setAvailableSlots(slots);
            position.setApplicationDeadline(deadline);

            entityManager.merge(position);

        } catch (SecurityException se) {
            throw new EJBException(se.getMessage());
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public void deleteAllPositions(Long currentUserId, boolean isCompany) {
        try {
            StringBuilder jpql = new StringBuilder("SELECT p FROM Position p");

            if (isCompany && currentUserId != null) {
                jpql.append(" WHERE p.user.id = :userId");
            }

            TypedQuery<Position> query = entityManager.createQuery(jpql.toString(), Position.class);

            if (isCompany && currentUserId != null) {
                query.setParameter("userId", currentUserId);
            }

            List<Position> positionsToDelete = query.getResultList();

            for (Position p : positionsToDelete) {
                // deleted object would be re-saved by cascade without this step
                if (p.getUser() != null) {
                    p.getUser().getPositions().remove(p);
                    p.setUser(null);
                }

                entityManager.remove(p);
            }

            entityManager.flush();

            LOG.info("Deleted " + positionsToDelete.size() + " positions" + (isCompany ? " for user " + currentUserId : " (Global Delete)"));

        } catch (Exception ex) {
            LOG.severe("Error deleting positions: " + ex.getMessage());
            throw new EJBException(ex);
        }
    }

}


