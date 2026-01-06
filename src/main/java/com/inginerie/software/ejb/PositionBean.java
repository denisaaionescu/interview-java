package com.inginerie.software.ejb;

import com.inginerie.software.common.PositionDto;
import com.inginerie.software.entities.Position;
import jakarta.ejb.EJBException;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

@Stateless
public class PositionBean {
    private static final Logger LOG = Logger.getLogger(PositionBean.class.getName());

    @PersistenceContext
    EntityManager entityManager;

    public List<PositionDto> findAllPositions() {
        try {
            TypedQuery<Position> query = entityManager.createQuery("SELECT p FROM Position p", Position.class);
            List<Position> positions = query.getResultList();
            return copyPositionsToDto(positions);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public PositionDto findPositionById(Long id) {
        try {
            Position position = entityManager.find(Position.class, id);
            if (position == null) return null;
            return copyPositionToDto(position);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }
    private List<PositionDto> copyPositionsToDto(List<Position> positions) {
        List<PositionDto> dtos = new ArrayList<>();
        for (Position position : positions) {
            dtos.add(copyPositionToDto(position));
        }
        return dtos;
    }

    private PositionDto copyPositionToDto(Position position) {
        return new PositionDto(
                position.getId(),
                position.getTitle(),
                position.getDescription(),
                position.getRequirements(),
                position.getApplicationDeadline(),
                position.getAvailableSlots(),
                position.getStatus()
        );
    }

    public void createPosition(Position position) {
        try {
            entityManager.persist(position);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public void updatePosition(Position position) {
        try {
            entityManager.merge(position);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public void deletePosition(Long id) {
        try {
            Position position = entityManager.find(Position.class, id);
            if (position != null) {
                entityManager.remove(position);
            }
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }



}
