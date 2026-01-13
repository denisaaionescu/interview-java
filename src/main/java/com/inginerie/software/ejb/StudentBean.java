package com.inginerie.software.ejb;

import com.inginerie.software.common.ApplicationDetailsDto;
import com.inginerie.software.common.FileDto;
import com.inginerie.software.common.StudentDto;

import com.inginerie.software.entities.Application;
import com.inginerie.software.entities.File;
import com.inginerie.software.entities.Student;
import jakarta.ejb.EJBException;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

@Stateless
public class StudentBean {

    private static final Logger LOG = Logger.getLogger(StudentBean.class.getName());

    @PersistenceContext
    private EntityManager entityManager;

    public List<StudentDto> findAllStudents() {
        try {
            TypedQuery<Student> query = entityManager.createQuery("SELECT s FROM Student s", Student.class);
            List<Student> students = query.getResultList();
            return copyStudentsToDto(students);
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
        return new StudentDto(
                student.getId(),
                student.getYear(),
                student.getDescription(),
                student.getMajor(),
                null,
                null
        );
    }

    public void createStudent(String firstName, String lastName, String email,
                              String major, int year, String description,
                              List <Long> fileIds,List<Long> applicationIds) {
        try {
            Student student = new Student();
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
            if (applicationIds != null && !applicationIds.isEmpty()) {
                List<Application> apps = new ArrayList<>();
                for (Long appId : applicationIds) {
                    Application app = entityManager.find(Application.class, appId);
                    if (app != null) {
                        apps.add(app);
                    }
                }
                student.setApplications(apps);
            }

            entityManager.persist(student);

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

    public void deleteStudent(Long id) {
        try {
            Student student = entityManager.find(Student.class, id);
            if (student != null) {
                entityManager.remove(student);
            }
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }
}
