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
                    p.getStatus() != null ? Enum.valueOf(com.inginerie.software.common.Status.class, p.getStatus()) : null
            );
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    private List<PositionDto> copyPositionsToDto(List<Position> positions) {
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
                    p.getStatus() != null ? Enum.valueOf(com.inginerie.software.common.Status.class, p.getStatus()) : null
            ));
        }
        return dtos;
    }


}
