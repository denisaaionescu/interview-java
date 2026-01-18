package com.inginerie.software.ejb;

import com.inginerie.software.entities.Role;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.logging.Logger;

@Stateless
public class RoleBean {
    private static final Logger LOG = Logger.getLogger(RoleBean.class.getName());

    @PersistenceContext
    EntityManager entityManager;

    public void createRole(String role, String userEmail) {
        LOG.info("createRole");
        Role userRole = new Role();
        userRole.setUserEmail(userEmail);
        userRole.setRoleName(role);
        entityManager.persist(userRole);
    }
}
