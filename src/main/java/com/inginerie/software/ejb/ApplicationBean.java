package com.inginerie.software.ejb;

import com.inginerie.software.common.ApplicationDto;
import com.inginerie.software.common.StudentDto;
import com.inginerie.software.entities.Application;
import jakarta.ejb.EJBException;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

@Stateless
public class ApplicationBean {
    private static final Logger LOG = Logger.getLogger(ApplicationBean.class.getName());

    @PersistenceContext
    EntityManager entityManager;

    public List<ApplicationDto> findAllApplications() {
        try {
            TypedQuery<Application> query = entityManager.createQuery("SELECT a FROM Application a", Application.class);
            List<Application> applications = query.getResultList();
            return copyApplicationsToDto(applications);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public ApplicationDto findApplicationById(Long id) {
        try {
            Application app = entityManager.find(Application.class, id);
            if (app == null) return null;
            return copyApplicationToDto(app);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    private ApplicationDto copyApplicationToDto(Application app) {
        StudentDto studentDto = null;
        if (app.getStudent() != null) {
            String fullName = app.getStudent().getUser() != null
                    ? app.getStudent().getUser().getFirstname() + " " + app.getStudent().getUser().getLastname()
                    : null;

            studentDto = new StudentDto(
                    app.getStudent().getId(),
                    fullName,
                    app.getStudent().getYear(),
                    app.getStudent().getSpecialization(),
                    app.getStudent().getCv() != null ? app.getStudent().getCv().getFilename() : null
            );
        }

        String positionTitle = app.getPosition() != null ? app.getPosition().getTitle() : null;

        return new ApplicationDto(
                app.getId(),
                studentDto,
                positionTitle,
                app.getStatus(),
                app.getInterviewSummary(),
                app.getFinalGrade(),
                app.getApplicationDate()
        );
    }

    private List<ApplicationDto> copyApplicationsToDto(List<Application> applications) {
        List<ApplicationDto> dtos = new ArrayList<>();
        for (Application app : applications) {
            dtos.add(copyApplicationToDto(app));
        }
        return dtos;
    }

    public void createApplication(Application app) {
        try {
            entityManager.persist(app);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public void updateApplication(Application app) {
        try {
            entityManager.merge(app);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public void deleteApplication(Long id) {
        try {
            Application app = entityManager.find(Application.class, id);
            if (app != null) {
                entityManager.remove(app);
            }
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }
}
