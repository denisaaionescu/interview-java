package com.inginerie.software.ejb;

import com.inginerie.software.common.*;

import com.inginerie.software.entities.Application;
import com.inginerie.software.entities.File;
import com.inginerie.software.entities.Role;
import com.inginerie.software.entities.Student;
import com.inginerie.software.entities.User;
import jakarta.ejb.EJBException;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.PersistenceException;
import jakarta.persistence.TypedQuery;
import jakarta.validation.ConstraintViolationException;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

@Stateless
public class StudentBean {

    private static final Logger LOG = Logger.getLogger(StudentBean.class.getName());

    @PersistenceContext
    private EntityManager entityManager;

    @Inject
    private UserBean userBean;

    public List<StudentDto> findAllStudents() {
        try {
            TypedQuery<Student> query = entityManager.createQuery("SELECT s FROM Student s", Student.class);
            List<Student> students = query.getResultList();
            return copyStudentsToDto(students);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public List<StudentDetailsDto> findAllStudentsDetails() {
        LOG.info("findAllStudentsDetails");
        try {
            TypedQuery<Student> query = entityManager.createQuery("SELECT s FROM Student s ORDER BY s.lastName", Student.class);
            List<Student> students = query.getResultList();
            return copyStudentsToDetailsDto(students);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public List<StudentDetailsDto> findAllStudentsDetailsPaginated(int page, int pageSize) {
        LOG.info("findAllStudentsDetailsPaginated - page: " + page + ", pageSize: " + pageSize);
        try {
            TypedQuery<Student> query =
                    entityManager.createQuery("SELECT s FROM Student s ORDER BY s.lastName", Student.class);
            query.setFirstResult((page - 1) * pageSize);
            query.setMaxResults(pageSize);
            List<Student> students = query.getResultList();
            return copyStudentsToDetailsDto(students);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public long countAllStudents() {
        LOG.info("countAllStudents");
        try {
            TypedQuery<Long> query = entityManager.createQuery(
                    "SELECT COUNT(s) FROM Student s", Long.class);
            return query.getSingleResult();
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public StudentDto findStudentById(Long id) {
        try {
            Student student = entityManager.find(Student.class, id);
            if (student == null) return null;

            return copyStudentToDto(student);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    private List<StudentDto> copyStudentsToDto(List<Student> students) {
        List<StudentDto> dtos = new ArrayList<>();
        for (Student student : students) {
            dtos.add(copyStudentToDto(student));
        }
        return dtos;
    }

    private StudentDto copyStudentToDto(Student student) {
        // Get profile picture (image files)
        FileDto pfp = student.getFiles().stream()
                .filter(f -> f.getFileType() != null && f.getFileType().startsWith("image/"))
                .findFirst()
                .map(f -> new FileDto(f.getId(), f.getFilename(), f.getFileType(), f.getContent()))
                .orElse(null);

        // Get CV (non-image files like PDF, DOC, etc.)
        FileDto cv = student.getFiles().stream()
                .filter(f -> f.getFileType() != null && !f.getFileType().startsWith("image/"))
                .findFirst()
                .map(f -> new FileDto(f.getId(), f.getFilename(), f.getFileType(), f.getContent()))
                .orElse(null);

        return new StudentDto(
                student.getId(),
                student.getYear(),
                student.getDescription(),
                student.getMajor(),
                pfp,
                cv,
                null
        );
    }

    private StudentDto copyStudentToDtoWithApplications(Student student) {
        // Get profile picture (image files)
        FileDto pfp = student.getFiles().stream()
                .filter(f -> f.getFileType() != null && f.getFileType().startsWith("image/"))
                .findFirst()
                .map(f -> new FileDto(f.getId(), f.getFilename(), f.getFileType(), f.getContent()))
                .orElse(null);

        // Get CV (non-image files like PDF, DOC, etc.)
        FileDto cv = student.getFiles().stream()
                .filter(f -> f.getFileType() != null && !f.getFileType().startsWith("image/"))
                .findFirst()
                .map(f -> new FileDto(f.getId(), f.getFilename(), f.getFileType(), f.getContent()))
                .orElse(null);

        // Get applications
        List<ApplicationDetailsDto> applications = student.getApplications().stream()
                .map(app -> {
                    String companyName = "N/A";
                    if (app.getPosition() != null && app.getPosition().getUser() != null) {
                        User user = app.getPosition().getUser();
                        if (user.getCompanyProfile() != null) {
                            companyName = user.getCompanyProfile().getName();
                        }
                    }

                    return new ApplicationDetailsDto(
                            app.getId(),
                            student.getFirstName() + " " + student.getLastName(),
                            app.getPosition() != null ? app.getPosition().getTitle() : "N/A",
                            companyName,
                            app.getApplicationDate(),
                            app.getStatus() != null ? app.getStatus().toString() : "PENDING"
                    );
                })
                .toList();

        return new StudentDto(
                student.getId(),
                student.getYear(),
                student.getDescription(),
                student.getMajor(),
                pfp,
                cv,
                applications
        );
    }

    private List<StudentDetailsDto> copyStudentsToDetailsDto(List<Student> students) {
        List<StudentDetailsDto> dtos = new ArrayList<>();
        for (Student student : students) {
            dtos.add(copyStudentToDetailsDto(student));
        }
        return dtos;
    }

    private StudentDetailsDto copyStudentToDetailsDto(Student student) {
        // Check if student has any applications with approved status
        boolean hasInternship = student.getApplications().stream()
                .anyMatch(app -> app.getStatus() != null &&
                        app.getStatus() == Status.APPROVED);

        return new StudentDetailsDto(
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                student.getMajor(),
                hasInternship,
                student.getDescription()
        );
    }

    private void assignRoleToUser(String userEmail, String role) {
        LOG.info("assignRoleToUser");
        Role userRole = new Role();
        userRole.setUserEmail(userEmail);
        userRole.setRoleName(role);
        entityManager.persist(userRole);
    }
  
    public void createStudent(String firstName, String lastName, String email, String passwordHash,
                              String major, int year) {
        try {
            Student student = new Student();
            student.setPasswordHash(passwordHash);
            student.setFirstName(firstName);
            student.setLastName(lastName);
            student.setEmail(email);
            student.setMajor(major);
            student.setYear(year);
            student.setStatus(Status.APPROVED);

            entityManager.persist(student);
            entityManager.flush();

            assignRoleToUser(email, "STUDENT");

        }catch (PersistenceException e) {
            if (e.getCause() instanceof ConstraintViolationException) {
                LOG.warning("Skipping duplicate email: " + email);
                return; // Skip this student
            }
            throw new EJBException(e);
        }
        catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public void updateStudent(String firstName, String lastName, String email,
                              String major, int year, String description,
                              List<Long> fileIds, List<Long> applicationIds, Long studentId) {
        try {
            Student student = entityManager.find(Student.class, studentId);
            if (student == null) {
                throw new EJBException("Student not found with ID: " + studentId);
            }

            student.setFirstName(firstName);
            student.setLastName(lastName);
            student.setEmail(email);
            student.setMajor(major);
            student.setYear(year);
            student.setDescription(description);

            if (fileIds != null && !fileIds.isEmpty()) {
                List<File> files = new ArrayList<>();
                for (Long fileId : fileIds) {
                    File file = entityManager.find(File.class, fileId);
                    if (file != null) {
                        files.add(file);
                    }
                }
                student.setFiles(files);
            }

            if (applicationIds != null) {
                List<Application> apps = new ArrayList<>();
                for (Long appId : applicationIds) {
                    Application app = entityManager.find(Application.class, appId);
                    if (app != null) {
                        apps.add(app);
                    }
                }
                student.setApplications(apps);
            }

            entityManager.merge(student);

        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public void deleteStudent(Long id) {
        LOG.info("Attempting to delete student with ID: " + id);
        try {
            Student student = entityManager.find(Student.class, id);
            if (student == null) {
                LOG.warning("Student not found with ID: " + id);
                return;
            }

            LOG.info("Found student: " + student.getFirstName() + " " + student.getLastName());

            // First, delete roles associated with this user's email
            String email = student.getEmail();
            if (email != null) {
                LOG.info("Deleting roles for email: " + email);
                int deletedRoles = entityManager.createQuery("DELETE FROM Role r WHERE r.userEmail = :email")
                        .setParameter("email", email)
                        .executeUpdate();
                LOG.info("Deleted " + deletedRoles + " role(s)");
            }

            // Clear positions (if any - though students shouldn't have positions)
            if (student.getPositions() != null && !student.getPositions().isEmpty()) {
                LOG.info("Clearing " + student.getPositions().size() + " positions");
                student.getPositions().clear();
            }

            // Clear applications (will cascade delete messages)
            if (student.getApplications() != null && !student.getApplications().isEmpty()) {
                LOG.info("Clearing " + student.getApplications().size() + " applications");
                student.getApplications().clear();
            }

            // Clear files
            if (student.getFiles() != null && !student.getFiles().isEmpty()) {
                LOG.info("Clearing " + student.getFiles().size() + " files");
                student.getFiles().clear();
            }

            // Flush to ensure cascades are processed
            entityManager.flush();

            // Now remove the student
            LOG.info("Removing student entity");
            entityManager.remove(student);
            entityManager.flush();

            // Clear the persistence context to force a fresh read from DB
            entityManager.clear();

            // Verify deletion
            Student deletedStudent = entityManager.find(Student.class, id);
            if (deletedStudent == null) {
                LOG.info("Successfully deleted student with ID: " + id + " - VERIFIED in database");
            } else {
                LOG.severe("Student with ID: " + id + " still exists in database after deletion attempt!");
                throw new EJBException("Failed to delete student - still exists in database");
            }
        } catch (Exception ex) {
            LOG.severe("Error deleting student with ID " + id + ": " + ex.getMessage());
            ex.printStackTrace();
            throw new EJBException("Failed to delete student: " + ex.getMessage(), ex);
        }
    }

    private void validateHeaders(Sheet sheet) throws IOException {
        Row headerRow = sheet.getRow(0);
        if (headerRow == null) {
            throw new IOException("Excel file is missing header row");
        }

        String[] expectedHeaders = {"FirstName", "LastName", "Email", "PasswordHash", "Major", "Year"};

        for (int i = 0; i < expectedHeaders.length; i++) {
            Cell cell = headerRow.getCell(i);
            String actualHeader = getCellValueAsString(cell);

            if (!expectedHeaders[i].equalsIgnoreCase(actualHeader.trim())) {
                throw new IOException(
                    String.format("Invalid header at column %d. Expected '%s' but found '%s'",
                        i + 1, expectedHeaders[i], actualHeader)
                );
            }
        }
    }

    public List<StudentCreationDto> parseExcelFile(InputStream inputStream, String fileName) throws IOException {
        List<StudentCreationDto> students = new ArrayList<>();
        Workbook workbook = null;

        try {
            // Determine file type and create appropriate workbook
            if (fileName.endsWith(".xlsx")) {
                workbook = new XSSFWorkbook(inputStream);
            } else if (fileName.endsWith(".xls")) {
                workbook = new HSSFWorkbook(inputStream);
            } else {
                throw new IOException("Unsupported file format. Please upload .xls or .xlsx file.");
            }

            Sheet sheet = workbook.getSheetAt(0);

            // Validate headers
            validateHeaders(sheet);

            // Skip header row (assuming first row contains headers)
            boolean firstRow = true;

            for (Row row : sheet) {
                if (firstRow) {
                    firstRow = false;
                    continue;
                }

                // Skip empty rows
                if (isRowEmpty(row)) {
                    continue;
                }

                // Expected columns: FirstName, LastName, Email, Password Hash, major, Year

                StudentCreationDto student = new StudentCreationDto(
                        null,
                        getCellValueAsString(row.getCell(0)),
                        getCellValueAsString(row.getCell(1)),
                        getCellValueAsString(row.getCell(2)),
                        getCellValueAsString(row.getCell(3)),
                        getCellValueAsString(row.getCell(4)),
                        getCellValueAsInt(row.getCell(5))
                );

                // Validate required fields
                if (student.getFirstName() != null && !student.getFirstName().isEmpty() &&
                        student.getLastName() != null && !student.getLastName().isEmpty() &&
                        student.getEmail() != null && !student.getEmail().isEmpty()) {
                    students.add(student);
                }
            }

        } finally {
            if (workbook != null) {
                workbook.close();
            }
        }

        return students;
    }

    private String getCellValueAsString(Cell cell) {
        if (cell == null) {
            return "";
        }

        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue().trim();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                } else {
                    // Convert numeric to string, removing decimal point if whole number
                    double numValue = cell.getNumericCellValue();
                    if (numValue == (long) numValue) {
                        return String.valueOf((long) numValue);
                    } else {
                        return String.valueOf(numValue);
                    }
                }
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                return cell.getCellFormula();
            case BLANK:
                return "";
            default:
                return "";
        }
    }

    private int getCellValueAsInt(Cell cell) {
        if (cell == null) {
            return 1; // Default year
        }

        switch (cell.getCellType()) {
            case NUMERIC:
                return (int) cell.getNumericCellValue();
            case STRING:
                try {
                    return Integer.parseInt(cell.getStringCellValue().trim());
                } catch (NumberFormatException e) {
                    return 1; // Default year
                }
            default:
                return 1; // Default year
        }
    }

    private boolean isRowEmpty(Row row) {
        if (row == null) {
            return true;
        }

        for (int cellNum = 0; cellNum < row.getLastCellNum(); cellNum++) {
            Cell cell = row.getCell(cellNum);
            if (cell != null && cell.getCellType() != CellType.BLANK &&
                    !getCellValueAsString(cell).isEmpty()) {
                return false;
            }
        }
        return true;
    }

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

    public FileDto getFileById(Long fileId) {
        LOG.info("getFileById - fileId: " + fileId);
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

    public void updateStudentDescription(Long studentId, String description) {
        LOG.info("updateStudentDescription - studentId: " + studentId);
        try {
            Student student = entityManager.find(Student.class, studentId);
            if (student == null) {
                throw new EJBException("Student not found with ID: " + studentId);
            }

            student.setDescription(description);
            entityManager.merge(student);

            LOG.info("Description updated successfully for student ID: " + studentId);
        } catch (Exception ex) {
            LOG.severe("Error updating description: " + ex.getMessage());
            throw new EJBException(ex);
        }
    }

    public Student findStudentByEmail(String email) {
        LOG.info("findStudentByEmail - email: " + email);
        try {
            TypedQuery<Student> query = entityManager.createQuery(
                    "SELECT s FROM Student s WHERE s.email = :email", Student.class);
            query.setParameter("email", email);
            List<Student> students = query.getResultList();

            if (students.isEmpty()) {
                LOG.warning("No student found with email: " + email);
                return null;
            }

            return students.get(0);
        } catch (Exception ex) {
            LOG.severe("Error finding student by email: " + ex.getMessage());
            throw new EJBException(ex);
        }
    }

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

    public ProfileDto getStudentProfileByEmail(String email) {
        LOG.info("getStudentProfileByEmail - email: " + email);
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

            // Create UserDto
            UserDto userDto = new UserDto(
                    student.getId(),
                    student.getFirstName(),
                    student.getLastName(),
                    student.getEmail(),
                    student.getStatus(),
                    null
            );

            // Create StudentDto with applications
            StudentDto studentDto = copyStudentToDtoWithApplications(student);

            // Create ProfileDto
            return new ProfileDto(userDto, studentDto, studentDto.getApplications());
        } catch (Exception ex) {
            LOG.severe("Error retrieving student profile for email: " + email + " - " + ex.getMessage());
            throw new EJBException(ex);
        }
    }
}
