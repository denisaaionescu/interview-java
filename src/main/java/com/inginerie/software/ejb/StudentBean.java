package com.inginerie.software.ejb;

import com.inginerie.software.common.StudentDto;
import com.inginerie.software.entities.Student;
import com.inginerie.software.entities.File;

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
                student.getUser() != null
                        ? student.getUser().getFirstname() + " " + student.getUser().getLastname()
                        : null,
                student.getYear(),
                student.getSpecialization(),
                student.getCv() != null ? student.getCv().getFilename() : null
        );
    }

    public void createStudent(Student student) {
        try {
            entityManager.persist(student);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public void updateStudent(Student student) {
        try {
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
