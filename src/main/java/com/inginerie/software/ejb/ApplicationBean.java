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
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Part;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.logging.Logger;

@Stateless
public class ApplicationBean {
    private static final Logger LOG = Logger.getLogger(ApplicationBean.class.getName());

    @PersistenceContext
    EntityManager entityManager;

    @Inject
    UserBean userBean;

    @Inject
    StudentBean studentBean;

    @Inject
    PositionBean positionBean;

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
//        StudentApplicationViewDto student = fetchStudentForApplication(app.getStudent().getId());

        Student student = app.getStudent();

        StudentApplicationViewDto studentApplicationViewDto = null;
        if (student != null) {
            studentApplicationViewDto = new StudentApplicationViewDto(
                    student.getId(),
                    student.getFirstName(),
                    student.getLastName(),
                    student.getEmail(),
                    student.getMajor(),
                    String.valueOf(student.getYear()),
                    fileBean.getCVByStudentId(student.getId())
            );
        }

        User recruiter = app.getPosition().getUser();

        CompanyApplicationViewDto companyApplicationViewDto = new CompanyApplicationViewDto(
                recruiter.getId(),
                recruiter.getFirstName(),
                recruiter.getLastName(),
                recruiter.getEmail(),
                recruiter.getCompanyProfile() != null ? recruiter.getCompanyProfile().getName() : "Unknown Company"
        );

        return new ApplicationViewDto(
                app.getId(),
                app.getStatus(),
                app.getApplicationDate(),
                app.getInterviewSummary(),
                app.getFinalGrade(),
                messageDtos,
                positionTitle,
                studentApplicationViewDto,
                companyApplicationViewDto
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
                                                String interviewSummary, Status status, Date applicationDate) {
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

            List<Message> msgs = new ArrayList<>();
            app.setMessages(msgs);

            entityManager.persist(app);
            entityManager.flush();

            if(status == Status.APPROVED) {
                updateApplicationStatus(app.getId().toString(), Status.APPROVED, "Assigned by department");
            }

            entityManager.refresh(app);
            entityManager.refresh(app.getStudent());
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

    public void createApplicationWithMessage(Long internshipId, String studentIdStr, String messageContent, Part cvPart, Status status) {

        Long studentId = null;
        try {
            studentId = Long.parseLong(studentIdStr);
        } catch (NumberFormatException e) {
            throw new RuntimeException(e);
        }

        // Check if student has already applied to this internship
        if (hasStudentApplied(internshipId, studentId)) {
            LOG.warning("Student with ID " + studentId + " has already applied to internship " + internshipId);
            throw new EJBException("Student with ID " + studentId + " has already applied to internship");
        }

        if (!positionBean.hasAvailableSlots(internshipId)) {
            LOG.warning("No available slots for internship ID " + internshipId);
            throw new EJBException("No available slots for internship ID " + internshipId);
        }
        // Handle CV file upload
        if (cvPart != null && cvPart.getSize() > 0) {
            LOG.info("Processing CV upload for user: " + studentId);

            String cvContentType = cvPart.getContentType();
            String fileName = cvPart.getSubmittedFileName();

            try (InputStream fileContent = cvPart.getInputStream()) {
                byte[] cvBytes = fileContent.readAllBytes();
                fileBean.uploadStudentCV(studentId, fileName, cvContentType, cvBytes);
            } catch (Exception e) {
                LOG.severe("Error uploading CV: " + e.getMessage());
                throw new EJBException("Error uploading CV", e);
            }
        }

        ApplicationViewDto dto = createApplication(internshipId, studentId, null,
                null, status, new Date());
        messageBean.createMessage(messageContent, studentId, dto.getId());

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

    public void updateApplicationStatus(String applicationId, Status newStatus, String interviewSummary) {

        Long appId;
        try {
            appId = Long.parseLong(applicationId);
        } catch (NumberFormatException e) {
            throw new EJBException(e);
        }

        Application app = entityManager.find(Application.class, appId);

        if (app == null) {
            throw new EJBException("Application not found with ID: " + applicationId);
        }

        if(newStatus == Status.APPROVED){
            Position position = app.getPosition();
            position.setAvailableSlots(position.getAvailableSlots() -1);

            //unenroll other applications for the same student
            Student student = app.getStudent();
            List<Application> applicationsToRemove = new ArrayList<>();

            for (Application application : student.getApplications()) {
                if (!Objects.equals(application.getId(), app.getId())) {
                    applicationsToRemove.add(application);
                }
            }

            for (Application application : applicationsToRemove) {
                student.getApplications().remove(application);
                position.getApplications().remove(application);
                entityManager.remove(application);
            }
         }
        app.setStatus(newStatus);
        app.setInterviewSummary(interviewSummary);
        entityManager.flush();
    }

    public void updateApplicationGrade(Long applicationId, Integer finalGrade) {
        if (finalGrade == null) {
            throw new EJBException("Final grade cannot be null");
        }

        Application app = entityManager.find(Application.class, applicationId);
        if (app == null) {
            throw new EJBException("Application not found with ID: " + applicationId);
        }
        app.setFinalGrade(finalGrade);
        entityManager.flush();
    }

    public void handleFinalDeadlineReached() {
        LOG.info("Final deadline has been reached! Deleting PENDING and REJECTED applications...");
        try {
            TypedQuery<Application> query = entityManager.createQuery(
                    "SELECT a FROM Application a WHERE a.status = :statusPending or a.status = :statusRejected", Application.class);
            query.setParameter("statusPending", Status.PENDING);
            query.setParameter("statusRejected", Status.REJECTED);
            List<Application> pendingApplications = query.getResultList();

            LOG.info("Found " + pendingApplications.size() + " applications to delete");

            for (Application app : pendingApplications) {
                // Create a copy of the messages list to avoid ConcurrentModificationException
                List<Message> messagesToDelete = new ArrayList<>(app.getMessages());

                // Clear the association first
                app.getMessages().clear();

                // Then delete the messages
                for (Message msg : messagesToDelete) {
                    entityManager.remove(msg);
                }

                // Finally, remove the application
                entityManager.remove(app);
            }

            entityManager.flush();
            LOG.info("Successfully deleted " + pendingApplications.size() + " applications and their associated messages");
        } catch (Exception e) {
            LOG.severe("Error handling final deadline reached: " + e.getMessage());
            e.printStackTrace();
            throw new EJBException(e);
        }
    }
}
