package com.inginerie.software.ejb;

import com.inginerie.software.common.PositionDetailsDto;
import com.inginerie.software.common.PositionDto;
import com.inginerie.software.common.Status;
import com.inginerie.software.entities.Application;
import com.inginerie.software.entities.Position;
import com.inginerie.software.entities.User;
import jakarta.ejb.EJBException;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.logging.Logger;

@Stateless
public class PositionBean {
    private static final Logger LOG = Logger.getLogger(PositionBean.class.getName());

    @PersistenceContext
    EntityManager entityManager;

    public List<PositionDto> findAllPositions() {
        try {
            TypedQuery<Position> query = entityManager.createQuery(
                    "SELECT p FROM Position p", Position.class);
            List<Position> positions = query.getResultList();
            return copyPositionsToDto(positions);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public PositionDto findPositionById(Long id) {
        try {
            Position p = entityManager.find(Position.class, id);
            if (p == null) return null;
            return new PositionDto(
                    p.getId(),
                    p.getTitle(),
                    p.getDescription(),
                    p.getRequirements(),
                    p.getApplicationDeadline(),
                    p.getAvailableSlots(),
                    null,
                    p.getStatus()
            );
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public List<PositionDto> copyPositionsToDto(List<Position> positions) {
        List<PositionDto> dtos = new ArrayList<>();
        for (Position p : positions) {
            dtos.add(new PositionDto(
                    p.getId(),
                    p.getTitle(),
                    p.getDescription(),
                    p.getRequirements(),
                    p.getApplicationDeadline(),
                    p.getAvailableSlots(),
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
        try {
            Position position = entityManager.find(Position.class, positionId);
            if (position != null) {
                entityManager.remove(position);
            }
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public List<PositionDetailsDto> findAllInFacultyPositions() {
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

            List<PositionDetailsDto> result = copyPositionsToDtoDetails(inFacultyPositions);
            LOG.info("Returning " + result.size() + " DTOs");
            LOG.info("=== findAllInFacultyPositions END ===");
            return result;
        } catch (Exception ex) {
            LOG.severe("Error finding in-faculty positions: " + ex.getMessage());
            ex.printStackTrace();
            throw new EJBException(ex);
        }
    }

    private List<PositionDetailsDto> copyPositionsToDtoDetails(List<Position> positions) {
        List<PositionDetailsDto> dtos = new ArrayList<>();
        for (Position p : positions) {
            String companyName = "In-Faculty Position";
            if (p.getUser() != null && p.getUser().getCompanyProfile() != null) {
                companyName = p.getUser().getCompanyProfile().getName();
            }

            dtos.add(new PositionDetailsDto(
                    p.getId(),
                    p.getTitle(),
                    companyName,
                    p.getApplicationDeadline(),
                    p.getStatus()
            ));
        }
        return dtos;
    }

}
