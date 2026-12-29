package com.example.studentmgmt.service;

import com.example.studentmgmt.dao.StudentDAO;
import com.example.studentmgmt.model.Course;
import com.example.studentmgmt.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentDAO dao;

    @Transactional
    public void addStudent(String name, double balance) {
        if (name.isBlank() || !Double.isFinite(balance) || balance < 0) throw new IllegalArgumentException("Valid name and nonnegative balance required");
        dao.saveStudent(new Student(name, balance));
    }

    @Transactional(readOnly = true)
    public List<Student> viewAllStudents() {
        return dao.getAllStudents();
    }

    @Transactional
    public void assignCourse(int studentId, int courseId) {
        Student s = dao.getStudent(studentId);
        Course c = dao.getCourse(courseId);
        if (s != null && c != null) {
            s.setCourse(c);
            dao.updateStudent(s);
        } else throw new IllegalArgumentException("Student or course not found");
    }

    @Transactional
    public void updateStudentName(int id, String newName) {
        Student s = dao.getStudent(id);
        if (s != null) {
            s.setName(newName);
            dao.updateStudent(s);
        }
    }

    @Transactional
    public void deleteStudent(int id) {
        dao.deleteStudent(id);
    }

    @Transactional
    public void addCourse(String name, String duration) {
        dao.saveCourse(new Course(name, duration));
    }
}
