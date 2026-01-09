package com.inginerie.software.ejb;

import com.inginerie.software.common.InternshipDetailsDto;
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

    public void createPosition(Status status, String title, String description,
                               String requirements, Integer availableSlots, Date applicationDeadline,
                               List<Long> applicationIds, Long userId) {
        try {
            Position position = new Position();
            position.setStatus(status);
            position.setTitle(title);
            position.setDescription(description);
            position.setRequirements(requirements);
            if (availableSlots != null) {
                position.setAvailableSlots(availableSlots);
            }
            position.setApplicationDeadline(applicationDeadline);

            if (applicationIds != null && !applicationIds.isEmpty()) {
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
            }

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
//
//
//    private List<InternshipDetailsDto> copyRowsToInternshipDetails(List<Object[]> rows) {
//        List<InternshipDetailsDto> result = new ArrayList<>();
//
//        for (Object[] row : rows) {
//            Position p = (Position) row[0];
//            String companyName = (String) row[1];
//
//            result.add(new InternshipDetailsDto(
//                    p.getId(),
//                    p.getTitle(),
//                    companyName,
//                    p.getApplicationDeadline(),
//                    p.getStatus()
//            ));
//        }
//
//        result.sort(Comparator.comparing(
//                d -> d.getStatus() != Status.PENDING
//        ));
//
//        return result;
//    }


}
