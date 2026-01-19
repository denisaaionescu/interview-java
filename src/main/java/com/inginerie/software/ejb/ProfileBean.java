package com.inginerie.software.ejb;

import com.inginerie.software.common.ProfileDto;
import com.inginerie.software.common.student.StudentProfileDto;
import com.inginerie.software.common.user.UserProfileDto;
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

        String role = roleBean.getRoleByEmail(userEmail);
        boolean isStudent = false;

        if (userIdParam != null && !userIdParam.isEmpty()) {
            LOG.info("Viewing other profile: " + userEmail);
            if (role.equals("STUDENT")) {
                isStudent = true;
                studentProfileDto = studentBean.getStudentProfileDtoByEmail(userEmail);
            } else {
                userProfileDto = userBean.getUserProfileDtoByEmail(userEmail);
            }


        } else {
            LOG.info("Viewing own profile: " + userEmail);

            if (role.equals("STUDENT")) {
                isStudent = true;
                studentProfileDto = studentBean.getStudentProfileDtoByEmail(userEmail);
            } else {
                userProfileDto = userBean.getUserProfileDtoByEmail(userEmail);
            }
        }

        return new ProfileDto(
                userProfileDto,
                studentProfileDto,
                isStudent
        );
    }
}
