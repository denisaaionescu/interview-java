package com.inginerie.software.ejb;

import com.inginerie.software.common.FileDto;
import com.inginerie.software.entities.File;
import com.inginerie.software.entities.Student;
import com.inginerie.software.entities.User;
import jakarta.ejb.EJBException;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.List;
import java.util.logging.Logger;

@Stateless
public class FileBean {
    private static final Logger LOG = Logger.getLogger(FileBean.class.getName());

    @PersistenceContext
    private EntityManager entityManager;

    @Inject
    private UserBean userBean;

    public FileDto findById(Long fileId) {
        LOG.info("findById - fileId: " + fileId);
        try {
            File file = entityManager.find(File.class, fileId);
            if (file == null) {
                LOG.warning("File not found with ID: " + fileId);
                return null;
            }

            return new FileDto(
                    file.getId(),
                    file.getFilename(),
                    file.getFileType(),
                    file.getContent()
            );
        } catch (Exception ex) {
            LOG.severe("Error retrieving file for ID: " + fileId + " - " + ex.getMessage());
            throw new EJBException(ex);
        }
    }

    public void uploadStudentPhoto(Long studentId, String filename, String fileType, byte[] content) {
        LOG.info("uploadStudentPhoto - studentId: " + studentId + ", filename: " + filename);
        try {
            Student student = entityManager.find(Student.class, studentId);
            if (student == null) {
                throw new EJBException("Student not found with ID: " + studentId);
            }

            // Remove existing photo if any
            List<File> files = student.getFiles();
            File existingPhoto = files.stream()
                    .filter(file -> file.getFileType() != null && file.getFileType().startsWith("image/"))
                    .findFirst()
                    .orElse(null);

            if (existingPhoto != null) {
                files.remove(existingPhoto);
                entityManager.remove(existingPhoto);
            }

            // Create new photo file
            File photo = new File();
            photo.setFilename(filename);
            photo.setFileType(fileType);
            photo.setContent(content);
            photo.setStudent(student);

            entityManager.persist(photo);
            files.add(photo);

            LOG.info("Photo uploaded successfully for student ID: " + studentId);
        } catch (Exception ex) {
            LOG.severe("Error uploading photo: " + ex.getMessage());
            throw new EJBException(ex);
        }
    }

    /**
     * Upload a CV for a student by student ID
     */
    public void uploadStudentCV(Long studentId, String filename, String fileType, byte[] content) {
        LOG.info("uploadStudentCV - studentId: " + studentId + ", filename: " + filename);
        try {
            Student student = entityManager.find(Student.class, studentId);
            if (student == null) {
                throw new EJBException("Student not found with ID: " + studentId);
            }

            // Remove existing CV if any
            List<File> files = student.getFiles();
            File existingCV = files.stream()
                    .filter(file -> file.getFileType() != null && !file.getFileType().startsWith("image/"))
                    .findFirst()
                    .orElse(null);

            if (existingCV != null) {
                files.remove(existingCV);
                entityManager.remove(existingCV);
            }

            // Create new CV file
            File cv = new File();
            cv.setFilename(filename);
            cv.setFileType(fileType);
            cv.setContent(content);
            cv.setStudent(student);

            entityManager.persist(cv);
            files.add(cv);

            LOG.info("CV uploaded successfully for student ID: " + studentId);
        } catch (Exception ex) {
            LOG.severe("Error uploading CV: " + ex.getMessage());
            throw new EJBException(ex);
        }
    }

    /**
     * Upload a photo for a student by email
     */
    public void uploadStudentPhotoByEmail(String email, String filename, String fileType, byte[] content) {
        LOG.info("uploadStudentPhotoByEmail - email: " + email + ", filename: " + filename);
        try {
            User user = userBean.findUserByEmail(email);
            if (user == null) {
                throw new EJBException("User not found with email: " + email);
            }

            if (!(user instanceof Student)) {
                throw new EJBException("User with email " + email + " is not a student");
            }

            Student student = (Student) user;

            // Remove existing photo if any
            List<File> files = student.getFiles();
            File existingPhoto = files.stream()
                    .filter(file -> file.getFileType() != null && file.getFileType().startsWith("image/"))
                    .findFirst()
                    .orElse(null);

            if (existingPhoto != null) {
                files.remove(existingPhoto);
                entityManager.remove(existingPhoto);
            }

            // Create new photo file
            File photo = new File();
            photo.setFilename(filename);
            photo.setFileType(fileType);
            photo.setContent(content);
            photo.setStudent(student);

            entityManager.persist(photo);
            files.add(photo);

            LOG.info("Photo uploaded successfully for student email: " + email);
        } catch (Exception ex) {
            LOG.severe("Error uploading photo: " + ex.getMessage());
            throw new EJBException(ex);
        }
    }

    /**
     * Upload a CV for a student by email
     */
    public void uploadStudentCVByEmail(String email, String filename, String fileType, byte[] content) {
        LOG.info("uploadStudentCVByEmail - email: " + email + ", filename: " + filename);
        try {
            User user = userBean.findUserByEmail(email);
            if (user == null) {
                throw new EJBException("User not found with email: " + email);
            }

            if (!(user instanceof Student)) {
                throw new EJBException("User with email " + email + " is not a student");
            }

            Student student = (Student) user;

            // Remove existing CV if any
            List<File> files = student.getFiles();
            File existingCV = files.stream()
                    .filter(file -> file.getFileType() != null && !file.getFileType().startsWith("image/"))
                    .findFirst()
                    .orElse(null);

            if (existingCV != null) {
                files.remove(existingCV);
                entityManager.remove(existingCV);
            }

            // Create new CV file
            File cv = new File();
            cv.setFilename(filename);
            cv.setFileType(fileType);
            cv.setContent(content);
            cv.setStudent(student);

            entityManager.persist(cv);
            files.add(cv);

            LOG.info("CV uploaded successfully for student email: " + email);
        } catch (Exception ex) {
            LOG.severe("Error uploading CV: " + ex.getMessage());
            throw new EJBException(ex);
        }
    }

    /**
     * Get photo by student ID
     */
    public FileDto getPhotoByStudentId(Long studentId) {
        LOG.info("getPhotoByStudentId - studentId: " + studentId);
        try {
            Student student = entityManager.find(Student.class, studentId);
            if (student == null) {
                LOG.warning("Student not found with ID: " + studentId);
                return null;
            }

            List<File> files = student.getFiles();
            if (files == null || files.isEmpty()) {
                LOG.info("No files found for student ID: " + studentId);
                return null;
            }

            // Filter to find the profile photo (image file type)
            File photo = files.stream()
                    .filter(file -> file.getFileType() != null && file.getFileType().startsWith("image/"))
                    .findFirst()
                    .orElse(null);

            if (photo == null) {
                LOG.info("No photo found for student ID: " + studentId);
                return null;
            }

            return new FileDto(
                    photo.getId(),
                    photo.getFilename(),
                    photo.getFileType(),
                    photo.getContent()
            );
        } catch (Exception ex) {
            LOG.severe("Error retrieving photo for student ID: " + studentId + " - " + ex.getMessage());
            throw new EJBException(ex);
        }
    }

    /**
     * Get photo by student email
     */
    public FileDto findPhotoByEmail(String email) {
        LOG.info("findPhotoByEmail - email: " + email);
        try {
            User user = userBean.findUserByEmail(email);
            if (user == null) {
                LOG.warning("User not found with email: " + email);
                return null;
            }

            if (!(user instanceof Student)) {
                LOG.warning("User with email " + email + " is not a student");
                return null;
            }

            Student student = (Student) user;

            List<File> files = student.getFiles();
            File photo = files.stream()
                    .filter(file -> file.getFileType() != null && file.getFileType().startsWith("image/"))
                    .findFirst()
                    .orElse(null);

            if (photo == null) {
                LOG.warning("No photo found for student with email: " + email);
                return null;
            }

            return new FileDto(
                    photo.getId(),
                    photo.getFilename(),
                    photo.getFileType(),
                    photo.getContent()
            );
        } catch (Exception ex) {
            LOG.severe("Error retrieving photo for email: " + email + " - " + ex.getMessage());
            throw new EJBException(ex);
        }
    }

    /**
     * Get CV by student ID
     */
    public FileDto getCVByStudentId(Long studentId) {
        LOG.info("getCVByStudentId - studentId: " + studentId);
        try {
            Student student = entityManager.find(Student.class, studentId);
            if (student == null) {
                LOG.warning("Student not found with ID: " + studentId);
                return null;
            }

            List<File> files = student.getFiles();
            if (files == null || files.isEmpty()) {
                LOG.info("No files found for student ID: " + studentId);
                return null;
            }

            // Filter to find the CV (non-image file type)
            File cv = files.stream()
                    .filter(file -> file.getFileType() != null && !file.getFileType().startsWith("image/"))
                    .findFirst()
                    .orElse(null);

            if (cv == null) {
                LOG.info("No CV found for student ID: " + studentId);
                return null;
            }

            return new FileDto(
                    cv.getId(),
                    cv.getFilename(),
                    cv.getFileType(),
                    cv.getContent()
            );
        } catch (Exception ex) {
            LOG.severe("Error retrieving CV for student ID: " + studentId + " - " + ex.getMessage());
            throw new EJBException(ex);
        }
    }

    /**
     * Get CV by student email
     */
    public FileDto findCVByEmail(String email) {
        LOG.info("findCVByEmail - email: " + email);
        try {
            User user = userBean.findUserByEmail(email);
            if (user == null) {
                LOG.warning("User not found with email: " + email);
                return null;
            }

            if (!(user instanceof Student)) {
                LOG.warning("User with email " + email + " is not a student");
                return null;
            }

            Student student = (Student) user;

            List<File> files = student.getFiles();
            File cv = files.stream()
                    .filter(file -> file.getFileType() != null && !file.getFileType().startsWith("image/"))
                    .findFirst()
                    .orElse(null);

            if (cv == null) {
                LOG.warning("No CV found for student with email: " + email);
                return null;
            }

            return new FileDto(
                    cv.getId(),
                    cv.getFilename(),
                    cv.getFileType(),
                    cv.getContent()
            );
        } catch (Exception ex) {
            LOG.severe("Error retrieving CV for email: " + email + " - " + ex.getMessage());
            throw new EJBException(ex);
        }
    }
}

