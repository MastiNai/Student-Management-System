package com.example.studentmgmt.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "payments")
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int paymentId;

    private int studentId;
    private double amount;

    @Temporal(TemporalType.TIMESTAMP)
    private Date paymentDate;

    public Payment() {}
    public Payment(int studentId, double amount) {
        this.studentId = studentId;
        this.amount = amount;
        this.paymentDate = new Date();
    }
}
