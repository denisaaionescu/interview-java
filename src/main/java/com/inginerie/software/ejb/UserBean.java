package com.inginerie.software.ejb;

import com.inginerie.software.common.CompanyProfileDto;
import com.inginerie.software.common.PositionDto;
import com.inginerie.software.common.UserDto;
import com.inginerie.software.entities.CompanyProfile;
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

    public List<UserDto> findAllUsers() {
        LOG.info("findAllUsers");
        try {
            TypedQuery<User> typedQuery = entityManager.createQuery("SELECT u FROM User u", User.class);
            List<User> users = typedQuery.getResultList();
            return copyUsersToDto(users);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }

    }

    @Inject
    private PositionBean positionBean;

    public UserDto findUserById(Long id) {
        try {
            User user = entityManager.find(User.class, id);
            if (user == null) return null;

            List<PositionDto> positionDtos =
                    user.getPositions() != null
                            ? positionBean.copyPositionsToDto(user.getPositions())
                            : new ArrayList<>();

            return new UserDto(
                    user.getId(),
                    user.getFirstname(),
                    user.getLastname(),
                    user.getEmail(),
                    user.getRole() != null ? user.getRole().getRoleName() : null,
                    positionDtos
            );
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    private List<UserDto> copyUsersToDto(List<User> users) {
        List<UserDto> userDtos = new ArrayList<>();

        for (User user : users) {

            List<PositionDto> positionDtos =
                    user.getPositions() != null
                            ? positionBean.copyPositionsToDto(user.getPositions())
                            : new ArrayList<>();

            UserDto userDto = new UserDto(
                    user.getId(),
                    user.getFirstname(),
                    user.getLastname(),
                    user.getEmail(),
                    user.getRole() != null ? user.getRole().getRoleName() : null,
                    positionDtos
            );

            userDtos.add(userDto);
        }

        return userDtos;
    }

}
