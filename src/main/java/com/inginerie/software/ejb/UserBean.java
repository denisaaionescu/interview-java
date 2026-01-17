package com.inginerie.software.ejb;

import com.inginerie.software.common.company.CompanyProfileDto;
import com.inginerie.software.common.position.PositionTableDto;
import com.inginerie.software.common.Status;
import com.inginerie.software.common.user.UserProfileDto;
import com.inginerie.software.entities.CompanyProfile;
import com.inginerie.software.entities.Role;
import com.inginerie.software.entities.User;
import jakarta.ejb.EJBException;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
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

    @Inject
    CompanyBean companyBean;

    @Inject
    PasswordBean passwordBean;
    //        TODO
    public List<UserProfileDto> findAllUsers() {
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
    //        TODO
    public List<UserProfileDto> findAllUsersWithCompanyProfile() {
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
    //        TODO
    public List<UserProfileDto> findAllUsersWithCompanyProfilePaginated(int page, int pageSize) {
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

    //        TODO
    public UserProfileDto findUserById(Long id) {
        try {
            User u = entityManager.find(User.class, id);
            if (u == null) return null;
            //        TODO
            return new UserProfileDto(
                    u.getId(),
                    u.getFirstName(),
                    u.getLastName(),
                    u.getEmail(),
                    u.getStatus(),
                    u.getCompanyProfile() != null ? new CompanyProfileDto(
                            u.getCompanyProfile().getId(),
                            u.getCompanyProfile().getName(),
                            u.getCompanyProfile().getDomain(),
                            u.getCompanyProfile().getWebsite(),
                            u.getCompanyProfile().getDescription()
                    ) : null,
                    null

            );
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public User findUserByEmail(String email) {
        LOG.info("findUserByEmail - email: " + email);
        try {
            TypedQuery<User> query = entityManager.createQuery(
                    "SELECT u FROM User u WHERE u.email = :email", User.class);
            query.setParameter("email", email);
            List<User> users = query.getResultList();

            if (users.isEmpty()) {
                LOG.warning("No user found with email: " + email);
                return null;
            }

            return users.get(0);
        } catch (Exception ex) {
            LOG.severe("Error finding user by email: " + ex.getMessage());
            throw new EJBException(ex);
        }
    }

    public UserProfileDto getCompanyProfileByEmail(String email) {
        LOG.info("getCompanyProfileByEmail - email: " + email);
        try {
            User user = findUserByEmail(email);
            if (user == null) {
                LOG.warning("User not found with email: " + email);
                return null;
            }

            if (user.getCompanyProfile() == null) {
                LOG.warning("User with email " + email + " does not have a company profile");
                return null;
            }

            // Create CompanyProfileDto
            CompanyProfile cp = user.getCompanyProfile();
            CompanyProfileDto companyProfileDto = new CompanyProfileDto(
                    cp.getId(),
                    cp.getName(),
                    cp.getDomain(),
                    cp.getWebsite(),
                    cp.getDescription()
            );

            // Create UserDto
            //        TODO
            UserProfileDto userProfileDto = new UserProfileDto(
                    user.getId(),
                    user.getFirstName(),
                    user.getLastName(),
                    user.getEmail(),
                    user.getStatus(),
                    companyProfileDto,
                    null
            );

            // Get positions for this user
            List<PositionTableDto> positions = user.getPositions().stream()
                    .map(pos -> new PositionTableDto(
                            pos.getId(),
                            pos.getTitle(),
                            cp.getName(),
                            pos.getApplicationDeadline(),
                            pos.getStatus()
                    ))
                    .toList();

            // Create ProfileDto
//            TODO
            return null;
//            return new UserProfileDto(userDto, positions);
        } catch (Exception ex) {
            LOG.severe("Error retrieving company profile for email: " + email + " - " + ex.getMessage());
            throw new EJBException(ex);
        }
    }

    //        TODO
    private List<UserProfileDto> copyUsersToDto(List<User> users) {
        List<UserProfileDto> userProfileDtos = new ArrayList<>();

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

            UserProfileDto userProfileDto = new UserProfileDto(
                    user.getId(),
                    user.getFirstName(),
                    user.getLastName(),
                    user.getEmail(),
                    user.getStatus(),
                    companyProfileDto,
                    null
            );
            userProfileDtos.add(userProfileDto);
        }

        return userProfileDtos;
    }

    private void assignRoleToUser(String userEmail, String role) {
        LOG.info("assignRoleToUser");
        Role userRole = new Role();
        userRole.setUserEmail(userEmail);
        userRole.setRoleName(role);
        entityManager.persist(userRole);
    }

    public void createUser(String firstName, String lastName, String email, String password, CompanyProfileDto companyProfileDto, Status status, String role) {
        try {
            User user = new User();
            user.setFirstName(firstName);
            user.setLastName(lastName);
            user.setEmail(email);
            user.setPasswordHash(passwordBean.convertToSha256(password));
            user.setStatus(status);

            entityManager.persist(user);

            if (companyProfileDto != null) {
                entityManager.flush();
                companyBean.createCompanyProfile(companyProfileDto.getName(),
                        companyProfileDto.getDomain(),
                        companyProfileDto.getWebsite(),
                        companyProfileDto.getDescription(),
                        user.getId());
            }

            assignRoleToUser(email, role);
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

    public Long getUserIdByEmail(String email) {
        try {
            TypedQuery<Long> query = entityManager.createQuery(
                    "SELECT u.id FROM User u WHERE u.email = :email", Long.class);
            query.setParameter("email", email);
            return query.getSingleResult();
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    /**
     * Update user status (for approve/reject company profiles)
     */
    public void updateUserStatus(Long userId, Status status) {
        LOG.info("Updating user status - userId: " + userId + ", status: " + status);
        try {
            User user = entityManager.find(User.class, userId);
            if (user == null) {
                LOG.warning("User not found with ID: " + userId);
                throw new EJBException("User not found with ID: " + userId);
            }

            user.setStatus(status);
            entityManager.merge(user);
            LOG.info("Successfully updated user " + userId + " status to " + status);
        } catch (Exception ex) {
            LOG.severe("Error updating user status: " + ex.getMessage());
            throw new EJBException(ex);
        }
    }
}
