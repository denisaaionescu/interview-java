package com.inginerie.software.ejb;

import com.inginerie.software.common.Status;
import com.inginerie.software.common.UserDto;
import com.inginerie.software.entities.CompanyProfile;
import com.inginerie.software.entities.Role;
import com.inginerie.software.entities.User;
import jakarta.ejb.EJBException;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

@Stateless
public class UserBean {
    private static final Logger LOG = Logger.getLogger(UserBean.class.getName());

    @PersistenceContext
    EntityManager entityManager;

    public List<UserDto> findAllUsers() {
        LOG.info("findAllUsers");
        try {
            TypedQuery<User> typedQuery =
                    entityManager.createQuery("SELECT u FROM User u", User.class);
            List<User> users = typedQuery.getResultList();
            return copyUsersToDto(users);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public UserDto findUserById(Long id) {
        try {
            User u = entityManager.find(User.class, id);
            if (u == null) return null;

            return new UserDto(
                    u.getId(),
                    u.getFirstName(),
                    u.getLastName(),
                    u.getEmail(),
                    u.getRole() != null ? u.getRole().getRoleName() : null,
                    u.getStatus(),
                    null
            );
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    private List<UserDto> copyUsersToDto(List<User> users) {
        List<UserDto> userDtos = new ArrayList<>();

        for (User user : users) {
            UserDto userDto = new UserDto(
                    user.getId(),
                    user.getFirstName(),
                    user.getLastName(),
                    user.getEmail(),
                    user.getRole() != null ? user.getRole().getRoleName() : null,
                    user.getStatus(),
                    null
            );
            userDtos.add(userDto);
        }

        return userDtos;
    }

    public void createUser(String firstName, String lastName, String email, String passwordHash,
                           Long roleId, Long companyProfileId, Status status) {
        try {
            User user = new User();
            user.setFirstName(firstName);
            user.setLastName(lastName);
            user.setEmail(email);
            user.setPasswordHash(passwordHash);

            Role role = entityManager.find(Role.class, roleId);
            user.setRole(role);

            if (companyProfileId != null) {
                CompanyProfile companyProfile = entityManager.find(CompanyProfile.class, companyProfileId);
                user.setCompanyProfile(companyProfile);
            }

            user.setStatus(status);

            entityManager.persist(user);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public void updateUser(Long userId, String firstName, String lastName, String email, String passwordHash,
                           Long roleId, Long companyProfileId, Status status) {
        try {
            User user = entityManager.find(User.class, userId);
            if (user == null) return;

            user.setFirstName(firstName);
            user.setLastName(lastName);
            user.setEmail(email);
            user.setPasswordHash(passwordHash);

            Role role = entityManager.find(Role.class, roleId);
            user.setRole(role);

            if (companyProfileId != null) {
                CompanyProfile companyProfile = entityManager.find(CompanyProfile.class, companyProfileId);
                user.setCompanyProfile(companyProfile);
            } else {
                user.setCompanyProfile(null);
            }

            user.setStatus(status);

            entityManager.merge(user);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public void deleteUser(Long userId) {
        try {
            User user = entityManager.find(User.class, userId);
            if (user != null) {
                entityManager.remove(user);
            }
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }
}


