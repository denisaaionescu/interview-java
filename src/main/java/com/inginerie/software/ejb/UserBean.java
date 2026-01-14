package com.inginerie.software.ejb;

import com.inginerie.software.common.CompanyProfileDto;
import com.inginerie.software.common.Status;
import com.inginerie.software.common.UserDto;
import com.inginerie.software.entities.CompanyProfile;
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

    public List<UserDto> findAllUsersWithCompanyProfile() {
        LOG.info("findAllUsersWithCompanyProfile");
        try {
            TypedQuery<User> typedQuery =
                    entityManager.createQuery("SELECT u FROM User u WHERE u.companyProfile IS NOT NULL ORDER BY u.status, u.companyProfile.name", User.class);
            List<User> users = typedQuery.getResultList();
            return copyUsersToDto(users);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public List<UserDto> findAllUsersWithCompanyProfilePaginated(int page, int pageSize) {
        LOG.info("findAllUsersWithCompanyProfilePaginated - page: " + page + ", pageSize: " + pageSize);
        try {
            TypedQuery<User> typedQuery =
                    entityManager.createQuery("SELECT u FROM User u WHERE u.companyProfile IS NOT NULL ORDER BY u.status, u.companyProfile.name", User.class);
            typedQuery.setFirstResult((page - 1) * pageSize);
            typedQuery.setMaxResults(pageSize);
            List<User> users = typedQuery.getResultList();
            return copyUsersToDto(users);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public long countAllUsersWithCompanyProfile() {
        LOG.info("countAllUsersWithCompanyProfile");
        try {
            TypedQuery<Long> query = entityManager.createQuery(
                    "SELECT COUNT(u) FROM User u WHERE u.companyProfile IS NOT NULL", Long.class);
            return query.getSingleResult();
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
            CompanyProfileDto companyProfileDto = null;
            if (user.getCompanyProfile() != null) {
                CompanyProfile cp = user.getCompanyProfile();
                companyProfileDto = new CompanyProfileDto(
                        cp.getId(),
                        cp.getName(),
                        cp.getDomain(),
                        cp.getWebsite(),
                        cp.getDescription()
                );
            }

            UserDto userDto = new UserDto(
                    user.getId(),
                    user.getFirstName(),
                    user.getLastName(),
                    user.getEmail(),
                    user.getStatus(),
                    companyProfileDto
            );
            userDtos.add(userDto);
        }

        return userDtos;
    }

    public void createUser(String firstName, String lastName, String email, String passwordHash, Long companyProfileId, Status status) {
        try {
            User user = new User();
            user.setFirstName(firstName);
            user.setLastName(lastName);
            user.setEmail(email);
            user.setPasswordHash(passwordHash);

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

    public void updateUser(Long userId, String firstName, String lastName, String email, String passwordHash, Long companyProfileId, Status status) {
        try {
            User user = entityManager.find(User.class, userId);
            if (user == null) return;

            user.setFirstName(firstName);
            user.setLastName(lastName);
            user.setEmail(email);
            user.setPasswordHash(passwordHash);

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
