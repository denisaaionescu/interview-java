package com.inginerie.software.ejb;

import com.inginerie.software.common.company.CompanyEditProfileDto;
import com.inginerie.software.common.company.CompanyProfileDto;
import com.inginerie.software.common.position.PositionProfileDto;
import com.inginerie.software.common.Status;
import com.inginerie.software.common.user.UserProfileDto;
import com.inginerie.software.common.user.UserSessionDto;
import com.inginerie.software.entities.*;
import jakarta.annotation.Nonnull;
import jakarta.ejb.EJBException;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.persistence.*;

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

    @Inject
    RoleBean roleBean;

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
                    null,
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

            return query.getSingleResult();
        } catch (Exception ex) {
            LOG.severe("Error finding user by email: " + ex.getMessage());
            throw new EJBException(ex);
        }
    }

    public UserProfileDto getUserProfileDtoByEmail(String email) {
        LOG.info("getCompanyProfileByEmail - email: " + email);
        try {
            User user = findUserByEmail(email);
            if (user == null) {
                LOG.warning("User not found with email: " + email);
                return null;
            }

            entityManager.refresh(user);

            CompanyProfile cp = user.getCompanyProfile();

            if (cp == null) {
                LOG.warning("User with email " + email + " does not have a company profile");
                return null;
            }

            entityManager.refresh(cp);

            return getUserProfileDto(cp, user);
        } catch (Exception ex) {
            LOG.severe("Error retrieving company profile for email: " + email + " - " + ex.getMessage());
            throw new EJBException(ex);
        }
    }

    @Nonnull
    private static UserProfileDto getUserProfileDto(CompanyProfile cp, User user) {
        CompanyProfileDto companyProfileDto = new CompanyProfileDto(
                cp.getId(),
                cp.getName(),
                cp.getDomain(),
                cp.getWebsite(),
                cp.getDescription()
        );

        List<PositionProfileDto> positionProfileDtos = new ArrayList<>();
        List<PositionProfileDto> acceptedPositions = new ArrayList<>();
        for (Position position : user.getPositions()) {
            PositionProfileDto positionProfileDto = new PositionProfileDto(
                    position.getId(),
                    position.getTitle(),
                    position.getApplicationDeadline(),
                    position.getStatus()
            );
            positionProfileDtos.add(positionProfileDto);
            if (position.getStatus() == Status.APPROVED) {
                acceptedPositions.add(positionProfileDto);
            }
        }

        return new UserProfileDto(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getStatus(),
                companyProfileDto,
                positionProfileDtos,
                acceptedPositions
        );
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
                    null,
                    null
            );
            userProfileDtos.add(userProfileDto);
        }

        return userProfileDtos;
    }

    public void createUser(String firstName, String lastName, String email, String password, Status status, String role, String companyName, String companyDomain, String companyWebsite, String companyDescription) {
        try {
            User user = new User();
            user.setFirstName(firstName);
            user.setLastName(lastName);
            user.setEmail(email);
            user.setPasswordHash(passwordBean.convertToSha256(password));
            user.setStatus(status);

            entityManager.persist(user);
            entityManager.flush();
            entityManager.refresh(user);

            companyBean.createCompanyProfile(companyName,
                    companyDomain,
                    companyWebsite,
                    companyDescription,
                    user.getId());

            roleBean.createRole(role, email);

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

    public UserSessionDto findUserContextByEmail(String email) {
        if (email == null) return null;

        try {
            // Querying Student directly ensures you get the right subclass
            User user = entityManager.createQuery(
                            "SELECT u FROM User u WHERE u.email = :email", User.class)
                    .setParameter("email", email)
                    .getSingleResult();

            return new UserSessionDto(user.getId(), user.getFirstName(), user.getLastName());
        } catch (NoResultException e) {
            LOG.info("No student found with email: " + email);
            return null;
        } catch (NonUniqueResultException e) {
            LOG.severe("Data Integrity Error: Multiple students found with email: " + email);
            return null;
        }
    }

    public CompanyEditProfileDto getCompanyEditProfile(Long userId) {
        LOG.info("getCompanyEditProfile for userId: " + userId);
        try {
            User user = entityManager.find(User.class, userId);

            if (user == null) {
                return null;
            }

            CompanyProfile cp = user.getCompanyProfile();

            return new CompanyEditProfileDto(
                    user.getId(),                // representativeId
                    cp.getId(),                  // companyId
                    cp.getName(),                // companyName
                    cp.getDomain(),              // domain
                    cp.getWebsite(),             // website
                    cp.getDescription(),         // description
                    user.getFirstName(),         // representativeFirstName
                    user.getLastName(),          // representativeLastName
                    user.getEmail()              // representativeEmail
            );
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public boolean isEmailTaken(String email, Long currentUserId) {
        List<User> users = entityManager.createQuery(
                        "SELECT u FROM User u WHERE u.email = :email AND u.id <> :userId", User.class)
                .setParameter("email", email)
                .setParameter("userId", currentUserId)
                .getResultList();
        return !users.isEmpty();
    }

    public void updateUserContactDetails(Long userId, String firstName, String lastName, String newEmail) throws Exception {
        User user = entityManager.find(User.class, userId);

        if (user != null) {
            String oldEmail = user.getEmail();

            if (!oldEmail.equalsIgnoreCase(newEmail)) {
                if (isEmailTaken(newEmail, userId)) {
                    throw new Exception("Email already in use by another account.");
                }
            }

            user.setFirstName(firstName);
            user.setLastName(lastName);

            if (!oldEmail.equalsIgnoreCase(newEmail)) {
                user.setEmail(newEmail);
                roleBean.updateRoleEmail(oldEmail, newEmail);
            }
        }
    }

    public void deleteUserAccount(Long userId) {
        LOG.info("Starting FORCE deletion for User ID: " + userId);
        try {
            User user = entityManager.find(User.class, userId);
            if (user == null) return;

            // 1. Curățăm relațiile complexe (Aplicații/Poziții) - la fel ca înainte
            if (user.getPositions() != null) {
                for (Position position : user.getPositions()) {
                    if (position.getApplications() != null) {
                        for (Application app : position.getApplications()) {
                            if (app.getStudent() != null) {
                                app.getStudent().getApplications().remove(app);
                            }
                            // Ștergem aplicația explicit ca să nu avem surprize
                            entityManager.remove(app);
                        }
                    }
                }
            }

            // 2. Salvăm ID-ul profilului ca să îl putem șterge manual după ce rupem legătura
            Long companyProfileId = null;
            if (user.getCompanyProfile() != null) {
                companyProfileId = user.getCompanyProfile().getId();
            }

            // 3. Ștergem Rolurile (Critic pentru securitate)
            entityManager.createQuery("DELETE FROM Role r WHERE r.userEmail = :email")
                    .setParameter("email", user.getEmail())
                    .executeUpdate();

            // --- PASUL MAGIC (FIXUL) ---
            // Forțăm update-ul în baza de date folosind SQL Nativ.
            // Asta pune NULL pe coloana company_profile_id IMEDIAT, fără ca JPA să comenteze.
            entityManager.createNativeQuery("UPDATE users SET company_profile_id = NULL WHERE id = ?")
                    .setParameter(1, userId)
                    .executeUpdate();

            // Refresh la obiectul user ca JPA să știe că acum companyProfile este null
            entityManager.refresh(user);
            // ---------------------------

            // 4. Acum putem șterge profilul companiei liniștiți (dacă există)
            if (companyProfileId != null) {
                CompanyProfile profileToDelete = entityManager.find(CompanyProfile.class, companyProfileId);
                if (profileToDelete != null) {
                    entityManager.remove(profileToDelete);
                }
            }

            // 5. Ștergem User-ul
            entityManager.remove(user);

            // Executăm totul
            entityManager.flush();
            LOG.info("User and CompanyProfile deleted successfully.");

        } catch (Exception ex) {
            LOG.severe("CRITICAL ERROR deleting user: " + ex.getMessage());
            ex.printStackTrace();
            throw new EJBException(ex);
        }
    }
}
