package com.inginerie.software.ejb;

import com.inginerie.software.common.application.ApplicationViewDto;
import com.inginerie.software.common.application.MessageDto;
import com.inginerie.software.common.Status;
import com.inginerie.software.common.company.CompanyApplicationViewDto;
import com.inginerie.software.common.student.FileDto;
import com.inginerie.software.common.student.StudentApplicationViewDto;
import com.inginerie.software.entities.*;
import jakarta.ejb.EJBException;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.logging.Logger;

@Stateless
public class ApplicationBean {
    private static final Logger LOG = Logger.getLogger(ApplicationBean.class.getName());

    @PersistenceContext
    EntityManager entityManager;

    @Inject
    StudentBean studentBean;

    @Inject
    MessageBean messageBean;

    @Inject
    FileBean fileBean;

    public List<ApplicationViewDto> findAllApplications() {
        try {
            TypedQuery<Application> query = entityManager.createQuery("SELECT a FROM Application a", Application.class);
            List<Application> applications = query.getResultList();
            return copyApplicationsToDto(applications);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public ApplicationViewDto findApplicationById(Long id) {
        try {
            Application app = entityManager.find(Application.class, id);
            if (app == null) return null;
            return copyApplicationToDto(app);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    private ApplicationViewDto copyApplicationToDto(Application app) {
        String positionTitle = app.getPosition() != null ? app.getPosition().getTitle() : null;

        List<MessageDto> messageDtos = messageBean.copyMessagesToDtoList(app.getMessages());
        StudentApplicationViewDto student = fetchStudentForApplication(app.getStudent().getId());
        CompanyApplicationViewDto company = fetchCompanyForApplication(app.getPosition().getUser().getId());
        FileDto cv = fileBean.getCVByStudentId(student.getId());

        return new ApplicationViewDto(
                app.getId(),
                app.getStatus(),
                app.getApplicationDate(),
                app.getInterviewSummary(),
                app.getFinalGrade(),
                messageDtos,
                positionTitle,
                student,
                company,
                cv
        );
    }

    private StudentApplicationViewDto fetchStudentForApplication(Long studentId) {
        if (studentId == null) return null;

        Student studentEntity = entityManager.find(Student.class, studentId);

        if (studentEntity == null) return null;

        FileDto cvDto = fileBean.getCVByStudentId(studentEntity.getId());

        String yearString = String.valueOf(studentEntity.getYear());

        return new StudentApplicationViewDto(
                studentEntity.getId(),
                studentEntity.getFirstName(),
                studentEntity.getLastName(),
                studentEntity.getEmail(),
                studentEntity.getMajor(),
                yearString,
                cvDto
        );
    }

    private CompanyApplicationViewDto fetchCompanyForApplication(Long userId) {
        if (userId == null) return null;

        // Căutăm User-ul (Recruiter-ul)
        User recruiter = entityManager.find(User.class, userId);

        if (recruiter == null) return null;

        String companyName = "Unknown Company";
        if (recruiter.getCompanyProfile() != null) {
            companyName = recruiter.getCompanyProfile().getName();
        }

        return new CompanyApplicationViewDto(
                recruiter.getId(),
                recruiter.getFirstName(),
                recruiter.getLastName(),
                recruiter.getEmail(),
                companyName
        );
    }

    private List<ApplicationViewDto> copyApplicationsToDto(List<Application> applications) {
        List<ApplicationViewDto> dtos = new ArrayList<>();
        for (Application app : applications) {
            dtos.add(copyApplicationToDto(app));
        }
        return dtos;
    }

    public ApplicationViewDto createApplication(Long positionId, Long studentId, Integer finalGrade,
                                                String interviewSummary, Status status, Date applicationDate,
                                                List<Long> messageIds) {
        try {
            if (positionId == null || studentId == null) {
                throw new EJBException("positionId and studentId are required");
            }

            Application app = new Application();

            Position position = entityManager.find(Position.class, positionId);
            if (position == null) {
                throw new EJBException("Position not found with ID: " + positionId);
            }
            app.setPosition(position);

            Student student = entityManager.find(Student.class, studentId);
            if (student == null) {
                throw new EJBException("Student not found with ID: " + studentId);
            }
            app.setStudent(student);

            app.setFinalGrade(finalGrade);
            app.setInterviewSummary(interviewSummary);
            app.setStatus(status);
            app.setApplicationDate(applicationDate);

            if (messageIds != null && !messageIds.isEmpty()) {
                List<Message> msgs = new ArrayList<>();
                for (Long mid : messageIds) {
                    Message m = entityManager.find(Message.class, mid);
                    if (m != null) msgs.add(m);
                }
                app.setMessages(msgs);
            }

            entityManager.persist(app);
            entityManager.flush();
            return copyApplicationToDto(app);

        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public void updateApplication(Long applicationId, Long positionId, Long studentId, Integer finalGrade,
                                  String interviewSummary, Status status, Date applicationDate,
                                  List<Long> messageIds) {
        try {
            Application app = entityManager.find(Application.class, applicationId);
            if (app == null) {
                throw new EJBException("Application not found with ID: " + applicationId);
            }

            if (positionId != null) {
                Position position = entityManager.find(Position.class, positionId);
                if (position == null) {
                    throw new EJBException("Position not found with ID: " + positionId);
                }
                app.setPosition(position);
            }

            if (studentId != null) {
                Student student = entityManager.find(Student.class, studentId);
                if (student == null) {
                    throw new EJBException("Student not found with ID: " + studentId);
                }
                app.setStudent(student);
            }

            app.setFinalGrade(finalGrade);
            app.setInterviewSummary(interviewSummary);
            app.setStatus(status);
            app.setApplicationDate(applicationDate);

            if (messageIds != null) {
                List<Message> msgs = new ArrayList<>();
                for (Long mid : messageIds) {
                    Message m = entityManager.find(Message.class, mid);
                    if (m != null) msgs.add(m);
                }
                app.setMessages(msgs);
            }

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

    /**
     * Delete all PENDING applications for a student when they get assigned to an internship
     */
    public void deletePendingApplicationsByStudentId(Long studentId) {
        LOG.info("Deleting all PENDING applications for student ID: " + studentId);
        try {
            int deletedCount = entityManager.createQuery(
                    "DELETE FROM Application a WHERE a.student.id = :studentId AND a.status = :status")
                    .setParameter("studentId", studentId)
                    .setParameter("status", Status.PENDING)
                    .executeUpdate();

            LOG.info("Deleted " + deletedCount + " PENDING applications for student ID: " + studentId);
        } catch (Exception ex) {
            LOG.severe("Error deleting PENDING applications for student " + studentId + ": " + ex.getMessage());
            throw new EJBException(ex);
        }
    }

    public void createApplicationWithMessage(Long internshipId, Long studentId, String messageContent) {
        ApplicationViewDto dto = createApplication(internshipId, studentId, null,
                null, Status.PENDING, new Date(), new ArrayList<>());
//        TODO
        messageBean.createMessage(messageContent, new Date(), studentId, dto.getId());
    }

    public boolean hasStudentApplied(Long positionId, Long studentId) {
        try {
            TypedQuery<Long> query = entityManager.createQuery(
                    "SELECT COUNT(a) FROM Application a WHERE a.position.id = :positionId AND a.student.id = :studentId",
                    Long.class);
            query.setParameter("positionId", positionId);
            query.setParameter("studentId", studentId);
            Long count = query.getSingleResult();
            return count > 0;
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }
}
