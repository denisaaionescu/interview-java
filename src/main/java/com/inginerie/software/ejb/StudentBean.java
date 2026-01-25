package com.inginerie.software.ejb;

import com.inginerie.software.common.*;

import com.inginerie.software.common.application.ApplicationProfileDto;
import com.inginerie.software.common.pagination.ItemsPerPage;
import com.inginerie.software.common.pagination.Pagination;
import com.inginerie.software.common.position.PositionProfileDto;
import com.inginerie.software.common.student.*;
import com.inginerie.software.entities.Application;
import com.inginerie.software.entities.File;
import com.inginerie.software.entities.Student;
import com.inginerie.software.entities.User;
import jakarta.ejb.EJBException;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.PersistenceException;
import jakarta.persistence.TypedQuery;
import jakarta.servlet.http.Part;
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

    @Inject
    private FileBean fileBean;

    @Inject
    RoleBean roleBean;

    @Inject
    ApplicationBean applicationBean;

    @Inject
    HelperBean helperBean;

    @Inject
    PositionBean positionBean;

    @Inject
    PasswordBean passwordBean;

    public List<StudentProfileDto> findAllStudents() {
        try {
            TypedQuery<Student> query = entityManager.createQuery("SELECT s FROM Student s", Student.class);
            List<Student> students = query.getResultList();
            return copyStudentsToDto(students);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public List<StudentTableDto> findAllStudentsDetails() {
        LOG.info("findAllStudentsDetails");
        try {
            TypedQuery<Student> query = entityManager.createQuery("SELECT s FROM Student s ORDER BY s.lastName", Student.class);
            List<Student> students = query.getResultList();
            return copyStudentsToDetailsDto(students);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public List<StudentTableDto> findAllStudentsDetailsPaginated(int page, int pageSize) {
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

    public StudentProfileDto findStudentById(Long id) {
        try {
            Student student = entityManager.find(Student.class, id);
            if (student == null) return null;

            return copyStudentToDtoWithApplications(student);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    private List<StudentProfileDto> copyStudentsToDto(List<Student> students) {
        List<StudentProfileDto> dtos = new ArrayList<>();
        for (Student student : students) {
            dtos.add(copyStudentToDto(student));
        }
        return dtos;
    }

    private StudentProfileDto copyStudentToDto(Student student) {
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

        return new StudentProfileDto(
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                student.getYear(),
                student.getDescription(),
                student.getMajor(),
                pfp,
                cv,
                null,
                null,
                false
        );
    }

    public StudentProfileDto copyStudentToDtoWithApplications(Student student) {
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
        List<ApplicationProfileDto> applications = student.getApplications().stream()
                .map(app -> {
                    String companyName = "N/A";
                    if (app.getPosition() != null && app.getPosition().getUser() != null) {
                        User user = app.getPosition().getUser();
                        if (user.getCompanyProfile() != null) {
                            companyName = user.getCompanyProfile().getName();
                        }
                    }

                    return new ApplicationProfileDto(
                            app.getId(),
                            app.getApplicationDate(),
                            app.getStatus(),
                            companyName,
                            app.getPosition() != null ? app.getPosition().getTitle() : "N/A"
                    );
                })
                .toList();

        return new StudentProfileDto(
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                student.getYear(),
                student.getDescription(),
                student.getMajor(),
                pfp,
                cv,
                applications,
                null,
                false
        );
    }

    private List<StudentTableDto> copyStudentsToDetailsDto(List<Student> students) {
        List<StudentTableDto> dtos = new ArrayList<>();
        for (Student student : students) {
            dtos.add(copyStudentToDetailsDto(student));
        }
        return dtos;
    }

    private StudentTableDto copyStudentToDetailsDto(Student student) {
        // Check if student has any applications with approved status
        boolean hasInternship = student.getApplications().stream()
                .anyMatch(app -> app.getStatus() != null &&
                        app.getStatus() == Status.APPROVED);

        return new StudentTableDto(
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                student.getMajor(),
                hasInternship
        );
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

            roleBean.createRole("STUDENT", email);

        } catch (PersistenceException e) {
            if (e.getCause() instanceof ConstraintViolationException) {
                LOG.warning("Skipping duplicate email: " + email);
                return; // Skip this student
            }
            throw new EJBException(e);
        } catch (Exception ex) {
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

    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    public void deleteStudent(Long id) {
        LOG.info("Deleting student with ID: " + id);
        try {
            Student student = entityManager.find(Student.class, id);
            if (student == null) {
                LOG.warning("Student not found with ID: " + id);
                return;
            }

            // Delete roles associated with this user's email
            String email = student.getEmail();
            if (email != null) {
                entityManager.createQuery("DELETE FROM Role r WHERE r.userEmail = :email")
                        .setParameter("email", email)
                        .executeUpdate();
            }

            // Clear relationships
            if (student.getPositions() != null) {
                student.getPositions().clear();
            }
            if (student.getApplications() != null) {
                student.getApplications().clear();
            }
            if (student.getFiles() != null) {
                student.getFiles().clear();
            }

            entityManager.flush();
            entityManager.remove(student);
            entityManager.flush();

            LOG.info("Successfully deleted student with ID: " + id);
        } catch (Exception ex) {
            LOG.severe("Error deleting student with ID " + id + ": " + ex.getMessage());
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

    public List<StudentInputDto> parseExcelFile(InputStream inputStream, String fileName) throws IOException {
        List<StudentInputDto> students = new ArrayList<>();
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

                int year = getCellValueAsInt(row.getCell(5));
                if (year != 2 && year != 3) {
                    LOG.warning("Skipping student with invalid year: " + getCellValueAsString(row.getCell(2)));
                    continue;
                }

                StudentInputDto student = new StudentInputDto(
                        null,
                        getCellValueAsString(row.getCell(0)),
                        getCellValueAsString(row.getCell(1)),
                        getCellValueAsString(row.getCell(2)),
                        getCellValueAsString(row.getCell(3)),
                        getCellValueAsString(row.getCell(4)),
                        year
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
            entityManager.clear();
            TypedQuery<Student> query = entityManager.createQuery(
                    "SELECT s FROM Student s WHERE s.email = :email", Student.class);
            query.setParameter("email", email);

            return query.getSingleResult();
        } catch (Exception ex) {
            LOG.severe("Error finding student by email: " + ex.getMessage());
            throw new EJBException(ex);
        }
    }

    public StudentProfileDto getStudentProfileDtoByEmail(String email) {
        LOG.info("getStudentProfileByEmail - email: " + email);
        try {
            Student student = findStudentByEmail(email);
            if (student == null) {
                LOG.warning("Student not found with email: " + email);
                return null;
            }

            entityManager.refresh(student);

            boolean hasInternship = false;
            for (Application app : student.getApplications()) {
                if (app.getStatus() == Status.APPROVED) {
                    hasInternship = true;
                    break;
                }
            }

            FileDto profilePicture = fileBean.getPhotoByStudentId(student.getId());
            FileDto cv = fileBean.getCVByStudentId(student.getId());


            List<ApplicationProfileDto> applications = new ArrayList<>();
            for (Application app : student.getApplications()) {
                ApplicationProfileDto appDto = new ApplicationProfileDto(
                        app.getId(),
                        app.getApplicationDate(),
                        app.getStatus(),
                        app.getPosition().getUser().getCompanyProfile().getName(),
                        app.getPosition().getTitle()
                );
                applications.add(appDto);
            }

            List<PositionProfileDto> departmentPositions = positionBean.getAvailableFacultyPositions();

            return new StudentProfileDto(
                    student.getId(),
                    student.getFirstName(),
                    student.getLastName(),
                    student.getEmail(),
                    student.getYear(),
                    student.getDescription(),
                    student.getMajor(),
                    profilePicture,
                    cv,
                    applications,
                    departmentPositions,
                    hasInternship
            );
        } catch (Exception ex) {
            LOG.severe("Error retrieving student profile for email: " + email + " - " + ex.getMessage());
            throw new EJBException(ex);
        }
    }

    public List<ExportGradesDto> getStudentsWithGrades() {
        LOG.info("getStudentsWithGrades");
        try {
            TypedQuery<Student> query = entityManager.createQuery(
                    "SELECT s FROM Student s ORDER BY s.lastName", Student.class);
            List<Student> students = query.getResultList();

            List<ExportGradesDto> exportGradesDtoList = new ArrayList<>();
            for (Student student : students) {
                Integer grade = null;
                if (student.getApplications() != null && !student.getApplications().isEmpty()) {
                    grade = student.getApplications().getFirst().getFinalGrade();
                }

                ExportGradesDto dto = new ExportGradesDto(
                        student.getFirstName(),
                        student.getLastName(),
                        grade
                );
                exportGradesDtoList.add(dto);
            }

            return exportGradesDtoList;
        } catch (Exception ex) {
            LOG.severe("Error retrieving students with grades: " + ex.getMessage());
            throw new EJBException(ex);
        }
    }

    public int countAllStudents() {
        try {
            Long count = entityManager.createQuery("SELECT COUNT(s) FROM Student s", Long.class)
                    .getSingleResult();
            return count.intValue();
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }


    public List<StudentTableDto> getSortedStudentList() {
        List<StudentTableDto> students = new ArrayList<>();
        try {
            TypedQuery<Student> typedQuery =
                    entityManager.createQuery("SELECT s FROM Student s ORDER BY s.lastName", Student.class);
            List<Student> studentsFromDB = typedQuery.getResultList();

            for (Student s : studentsFromDB) {
                // Query pentru a verifica dacă studentul are internship aprobat
                Long hasInternshipCount = entityManager.createQuery(
                                "SELECT COUNT(a) FROM Application a WHERE a.student.id = :studentId AND a.status = :status",
                                Long.class
                        )
                        .setParameter("studentId", s.getId())
                        .setParameter("status", Status.APPROVED)
                        .getSingleResult();
                boolean hasInternship = hasInternshipCount > 0;

                StudentTableDto studentDto = new StudentTableDto(
                        s.getId(),
                        s.getFirstName(),
                        s.getLastName(),
                        s.getEmail(),
                        s.getMajor(),
                        hasInternship
                );
                students.add(studentDto);
            }

        } catch (Exception ex) {
            throw new EJBException(ex);
        }
        return students;
    }

    public List<StudentTableDto> filteredStudentsByInternshipStatus(List<StudentTableDto> initialList, String internshipStatus) {
        LOG.info("filteredStudentsByInternshipStatus");
        List<StudentTableDto> filteredList = new ArrayList<>();
        try {
            if (internshipStatus == null || internshipStatus.isEmpty()) {
                return initialList;
            }

            for (StudentTableDto student : initialList) {
                if (internshipStatus.equals("assigned") && student.isHasInternship()) {
                    filteredList.add(student);
                } else if (internshipStatus.equals("unassigned") && !student.isHasInternship()) {
                    filteredList.add(student);
                }
            }
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
        return filteredList;
    }

    public StudentListViewDto getStudentListView(int currentPage, String searchValue, String internshipStatus, String userEmail) {

//        get all students
        List<StudentTableDto> students = getSortedStudentList();

//        filter
        List<String> fieldsToSearch = List.of("firstName", "lastName", "major");
        List<StudentTableDto> filteredStudents = helperBean.getFilteredList(students, fieldsToSearch, searchValue);
        List<StudentTableDto> filteredStudentsByInternshipStatus = filteredStudentsByInternshipStatus(filteredStudents, internshipStatus);

//        filter by user role
        String userRole = roleBean.getRoleByEmail(userEmail);
        List<StudentTableDto> filteredInternshipsByRole = filterStudentsByRole(filteredStudentsByInternshipStatus, userRole);

//        paginate
        List<StudentTableDto> paginatedStudents = helperBean.getPaginatedList(filteredInternshipsByRole, currentPage, ItemsPerPage.STUDENTS_ON_PAGE);

        return new StudentListViewDto(
                paginatedStudents,
                new Pagination(
                        currentPage,
                        helperBean.calculateTotalPages(filteredStudentsByInternshipStatus.size(), ItemsPerPage.STUDENTS_ON_PAGE)
                )
        );
    }

    public List<StudentTableDto> filterStudentsByRole(List<StudentTableDto> students, String userRole) {
        if (userRole.equals("ADMIN") || userRole.equals("DEPARTMENT_REPRESENTATIVE")) {
            return students;
        }

        // a student can't see any other student
        if (userRole.equals("STUDENT")) {
            return new ArrayList<>();
        }

        List<StudentTableDto> filteredList = new ArrayList<>();

        for (StudentTableDto student : students) {
            // a company can see only unassigned students
            if (userRole.equals("COMPANY_REPRESENTATIVE")) {
                if (!student.isHasInternship()) {
                    filteredList.add(student);
                }
            }
        }

        return filteredList;
    }

    public StudentEditProfileDto getProfileData(String idParam, String userEmail, boolean isStaff) {
        Student student;

        if (isStaff) {
            Long id = Long.parseLong(idParam);
            student = entityManager.find(Student.class, id);
        } else {
            student = entityManager.createQuery("SELECT s FROM Student s WHERE s.email = :email", Student.class)
                    .setParameter("email", userEmail)
                    .getResultStream().findFirst().orElse(null);
        }


        if (student == null) return null;

        return new StudentEditProfileDto(
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                null,
                student.getMajor(),
                student.getDescription(),
                student.getYear(),
                fileBean.getPhotoByStudentId(student.getId()),
                fileBean.getCVByStudentId(student.getId())
        );
    }

    public void updateStudent(Long studentId, boolean isStaff,
                              String fName, String lName, String email,
                              String major, String yearStr, String pass,
                              String desc, Part photo, Part cv) {

        Student student = entityManager.find(Student.class, studentId);

        if (isStaff) {
            student.setFirstName(fName);
            student.setLastName(lName);
            student.setMajor(major);
            student.setYear(Integer.parseInt(yearStr));

            if (!email.equals(student.getEmail())) {
                roleBean.updateRoleEmail(student.getEmail(), email);
                student.setEmail(email);
            }

            if (pass != null && !pass.trim().isEmpty()) {
                student.setPasswordHash(passwordBean.convertToSha256(pass));
            }
        }

        student.setDescription(desc);

        try {
            if (photo != null && photo.getSize() > 0) {
                fileBean.uploadStudentPhoto(studentId, photo.getSubmittedFileName(), photo.getContentType(), photo.getInputStream().readAllBytes());
            }
            if (cv != null && cv.getSize() > 0) {
                fileBean.uploadStudentCV(studentId, cv.getSubmittedFileName(), cv.getContentType(), cv.getInputStream().readAllBytes());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void deleteAllStudents() {
        List<Student> students = entityManager.createQuery(
                        "SELECT s FROM Student s", Student.class)
                .getResultList();

        for (Student s : students) {
            entityManager.createQuery("DELETE FROM Role r WHERE r.userEmail = :email")
                    .setParameter("email", s.getEmail())
                    .executeUpdate();

            entityManager.remove(s);
        }
        entityManager.flush();
    }

}
