package com.inginerie.software.ejb;

import com.inginerie.software.common.*;
import com.inginerie.software.common.application.ApplicationProfileDto;
import com.inginerie.software.common.company.CompanyListViewDto;
import com.inginerie.software.common.company.CompanyTableDto;
import com.inginerie.software.common.position.PositionListViewDto;
import com.inginerie.software.common.position.PositionProfileDto;
import com.inginerie.software.common.position.PositionTableDto;
import com.inginerie.software.common.position.PositionViewDto;
import com.inginerie.software.entities.Application;
import com.inginerie.software.entities.CompanyProfile;
import com.inginerie.software.entities.Position;
import com.inginerie.software.entities.User;
import jakarta.ejb.EJBException;
import jakarta.ejb.Stateless;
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

    @PersistenceContext
    EntityManager entityManager;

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
                // Step 1: Delete all messages associated with applications of this position
                int deletedMessages = entityManager.createQuery(
                                "DELETE FROM Message m WHERE m.application.id IN " +
                                        "(SELECT a.id FROM Application a WHERE a.position.id = :positionId)")
                        .setParameter("positionId", positionId)
                        .executeUpdate();
                LOG.info("Deleted " + deletedMessages + " messages for position " + positionId);

                // Step 2: Delete all applications associated with this position
                int deletedApplications = entityManager.createQuery(
                                "DELETE FROM Application a WHERE a.position.id = :positionId")
                        .setParameter("positionId", positionId)
                        .executeUpdate();
                LOG.info("Deleted " + deletedApplications + " applications for position " + positionId);

                // Step 3: Now delete the position itself
                entityManager.remove(position);
                LOG.info("Successfully deleted position " + positionId);
            } else {
                LOG.warning("Position not found with ID: " + positionId);
            }
        } catch (Exception ex) {
            LOG.severe("Error deleting position " + positionId + ": " + ex.getMessage());
            ex.printStackTrace();
            throw new EJBException(ex);
        }
    }

    public List<PositionTableDto> findAllInFacultyPositions() {
        LOG.info("=== findAllInFacultyPositions START ===");
        try {
            // First, get all approved positions
            TypedQuery<Position> allQuery = entityManager.createQuery(
                    "SELECT p FROM Position p WHERE p.status = :status ORDER BY p.applicationDeadline",
                    Position.class);
            allQuery.setParameter("status", Status.APPROVED);
            List<Position> allPositions = allQuery.getResultList();
            LOG.info("Total approved positions: " + allPositions.size());

            // Filter manually for department representative positions
            List<Position> inFacultyPositions = new ArrayList<>();
            for (Position p : allPositions) {
                LOG.info("Checking position: ID=" + p.getId() + ", Title=" + p.getTitle() +
                        ", User=" + (p.getUser() != null ? p.getUser().getEmail() : "NULL"));

                if (p.getUser() != null) {
                    String userEmail = p.getUser().getEmail();

                    // Check if user has DEPARTMENT_REPRESENTATIVE role
                    TypedQuery<Long> roleQuery = entityManager.createQuery(
                            "SELECT COUNT(r) FROM Role r WHERE r.userEmail = :email AND r.roleName = :role",
                            Long.class);
                    roleQuery.setParameter("email", userEmail);
                    roleQuery.setParameter("role", "DEPARTMENT_REPRESENTATIVE");

                    Long count = roleQuery.getSingleResult();
                    LOG.info("  User " + userEmail + " has DEPARTMENT_REPRESENTATIVE role: " + (count > 0));

                    if (count > 0) {
                        inFacultyPositions.add(p);
                        LOG.info("  -> Added to in-faculty positions!");
                    }
                }
            }

            LOG.info("Found " + inFacultyPositions.size() + " in-faculty positions after filtering");

            List<PositionTableDto> result = copyPositionsToDtoDetails(inFacultyPositions);
            LOG.info("Returning " + result.size() + " DTOs");
            LOG.info("=== findAllInFacultyPositions END ===");
            return result;
        } catch (Exception ex) {
            LOG.severe("Error finding in-faculty positions: " + ex.getMessage());
            ex.printStackTrace();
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

    public PositionViewDto getViewInternshipDetails(Long positionId) {
        LOG.info("getViewInternshipDetails - positionId: " + positionId);
        try {
            // 1. Fetch Position entity by ID
            Position position = entityManager.find(Position.class, positionId);
            if (position == null) {
                LOG.warning("Position not found with ID: " + positionId);
                return null;
            }

            // 2. Query all applications for this position
            TypedQuery<Application> appQuery = entityManager.createQuery(
                    "SELECT a FROM Application a WHERE a.position.id = :positionId ORDER BY a.applicationDate",
                    Application.class);
            appQuery.setParameter("positionId", positionId);
            List<Application> applications = appQuery.getResultList();

            // Convert applications to DTOs
            List<ApplicationProfileDto> applicationDtos = new ArrayList<>();
            for (Application app : applications) {
                applicationDtos.add(new ApplicationProfileDto(
                        app.getId(),
                        app.getApplicationDate(),
                        app.getStatus(),
                        position.getTitle(),
                        position.getUser() != null && position.getUser().getCompanyProfile() != null
                                ? position.getUser().getCompanyProfile().getName()
                                : "In-Faculty Position"
                ));
            }


            // 3. Fetch User (company/department representative) for this position
            Long representativeId = null;
            String companyName = null;
            String representativeFirstName = null;
            String representativeLastName = null;
            String representativeEmail = null;

            if (position.getUser() != null) {
                User user = position.getUser();
                representativeId = user.getId();
                representativeFirstName = user.getFirstName();
                representativeLastName = user.getLastName();
                representativeEmail = user.getEmail();

                if (user.getCompanyProfile() != null) {
                    companyName = user.getCompanyProfile().getName();
                } else {
                    companyName = "In-Faculty Position";
                }
            }
            //TODO
            // 5. Return PositionViewDto
//            return new PositionViewDto(
//                    position.getId(),
//                    position.getTitle(),
//                    position.getDescription(),
//                    position.getRequirements(),
//                    position.getApplicationDeadline(),
//                    position.getAvailableSlots(),
//                    position.getStatus(),
//                    applicationDtos,
//                    representativeId,
//                    companyName,
//                    representativeFirstName,
//                    representativeLastName,
//                    representativeEmail
//            );
            return null;
        } catch (Exception ex) {
            LOG.severe("Error getting view internship details for position ID " + positionId + ": " + ex.getMessage());
            throw new EJBException(ex);
        }
    }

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

    public List<PositionTableDto> getSortedPositionList(int currentPage, int positionsOnPage, Long companyUserId) {
        LOG.info("getSortedPositionList - currentPage: " + currentPage + ", positionsOnPage: " + positionsOnPage);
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

            typedQuery.setFirstResult((currentPage - 1) * positionsOnPage);
            typedQuery.setMaxResults(positionsOnPage);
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

    public PositionListViewDto getPositionListView(int firstPage, int positionsOnPage, int currentPage, Long companyUserId) {
        int totalNumberOfPages = getTotalNumberOfPages(positionsOnPage, companyUserId);
        List<PositionTableDto> positions = getSortedPositionList(currentPage, positionsOnPage, companyUserId);
        return new PositionListViewDto(positions, totalNumberOfPages, currentPage, positions.size());
    }
}


