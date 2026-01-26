package com.inginerie.software.ejb;

import com.inginerie.software.entities.Role;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import java.util.Arrays;
import java.util.List;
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
        entityManager.flush();
    }

    public String getRoleByEmail(String userEmail) {
        LOG.info("getRoleByEmail");
        TypedQuery<Role> query = entityManager.createQuery(
                "SELECT r FROM Role r WHERE r.userEmail = :email", Role.class);
        query.setParameter("email", userEmail);
        Role role = query.getResultStream().findFirst().orElse(null);
        return role != null ? role.getRoleName() : "none";
    }

    public boolean canUserEditOtherProfiles(String userEmail) {
        String role = getRoleByEmail(userEmail);

        List<String> privilegedRoles = Arrays.asList("ADMIN", "DEPARTMENT_REPRESENTATIVE");

        return privilegedRoles.contains(role);
    }

    public void updateRoleEmail(String oldEmail, String newEmail) {
        if (oldEmail.equalsIgnoreCase(newEmail)) {
            return;
        }

        entityManager.createQuery(
                        "UPDATE Role r SET r.userEmail = :newEmail WHERE r.userEmail = :oldEmail")
                .setParameter("newEmail", newEmail)
                .setParameter("oldEmail", oldEmail)
                .executeUpdate();
    }
}
