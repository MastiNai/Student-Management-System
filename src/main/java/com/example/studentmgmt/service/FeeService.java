package com.example.studentmgmt.service;

import com.example.studentmgmt.dao.StudentDAO;
import com.example.studentmgmt.model.Payment;
import com.example.studentmgmt.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FeeService {

    @Autowired
    private StudentDAO dao;

    @Transactional
    public void makePayment(int studentId, double amount) {
        if (!Double.isFinite(amount) || amount <= 0) throw new IllegalArgumentException("Amount must be positive and finite");
        Student s = dao.getStudent(studentId);
        if (s == null) throw new RuntimeException("Student not found");
        if (s.getBalance() < amount) throw new RuntimeException("Insufficient balance");

        s.setBalance(s.getBalance() - amount);
        dao.updateStudent(s);
        dao.savePayment(new Payment(studentId, amount));
        System.out.println("Payment successful for Student ID: " + studentId);
    }

    @Transactional
    public void refundPayment(int studentId, double amount) {
        if (!Double.isFinite(amount) || amount <= 0) throw new IllegalArgumentException("Amount must be positive and finite");
        Student s = dao.getStudent(studentId);
        if (s == null) throw new RuntimeException("Student not found");

        s.setBalance(s.getBalance() + amount);
        dao.updateStudent(s);
        dao.savePayment(new Payment(studentId, -amount));
        System.out.println("Refund successful for Student ID: " + studentId);
    }
}
