package com.inginerie.software.ejb;

import com.inginerie.software.common.ProfileDto;
import com.inginerie.software.common.student.StudentProfileDto;
import com.inginerie.software.common.user.UserProfileDto;

import com.inginerie.software.entities.User;
import jakarta.ejb.EJBException;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.logging.Logger;

@Stateless
public class ProfileBean {
    private static final Logger LOG = Logger.getLogger(ProfileBean.class.getName());

    @PersistenceContext
    EntityManager entityManager;

    @Inject
    RoleBean roleBean;

    @Inject
    UserBean userBean;

    @Inject
    StudentBean studentBean;

    public ProfileDto getProfileDto(String userEmail, String userIdParam) {

        StudentProfileDto studentProfileDto = null;
        UserProfileDto userProfileDto = null;
        boolean isStudent = false;

        entityManager.clear();

        try {
            if (userIdParam != null && !userIdParam.isEmpty()) {
                LOG.info("Viewing other profile");

                Long userId = null;
                try {
                    userId = Long.parseLong(userIdParam);
                } catch (NumberFormatException e) {
                    throw new RuntimeException(e);
                }
                User user = entityManager.find(User.class, userId);
                if (roleBean.getRoleByEmail(user.getEmail()).equals("STUDENT")) {
                    isStudent = true;
                    studentProfileDto = studentBean.getStudentProfileDtoByEmail(user.getEmail());
                } else {
                    userProfileDto = userBean.getUserProfileDtoByEmail(user.getEmail());
                }
            } else {
                LOG.info("Viewing own profile: " + userEmail);

                if (roleBean.getRoleByEmail(userEmail).equals("STUDENT")) {
                    isStudent = true;
                    studentProfileDto = studentBean.getStudentProfileDtoByEmail(userEmail);
                } else {
                    userProfileDto = userBean.getUserProfileDtoByEmail(userEmail);
                }
            }
        } catch (Exception e) {
            throw new EJBException(e);
        }

        return new ProfileDto(
                userProfileDto,
                studentProfileDto,
                isStudent
        );
    }
}
