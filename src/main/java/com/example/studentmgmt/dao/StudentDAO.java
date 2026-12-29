package com.example.studentmgmt.dao;

import com.example.studentmgmt.model.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentDAO {

    @PersistenceContext
    private EntityManager entityManager;

    // CRUD
    public void saveStudent(Student student) {
        entityManager.persist(student);
    }

    public Student getStudent(int id) {
        return entityManager.find(Student.class, id);
    }

    public List<Student> getAllStudents() {
        return entityManager.createQuery("from Student", Student.class).getResultList();
    }

    public void updateStudent(Student student) {
        entityManager.merge(student);
    }

    public void deleteStudent(int id) {
        Student s = getStudent(id);
        if (s != null) entityManager.remove(s);
    }

    // Course operations
    public void saveCourse(Course course) {
        entityManager.persist(course);
    }

    public Course getCourse(int id) {
        return entityManager.find(Course.class, id);
    }

    // Payment log
    public void savePayment(Payment p) {
        entityManager.persist(p);
    }
}
