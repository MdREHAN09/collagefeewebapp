package com.model;

import java.sql.Date;

public class FeePayment {

    private int paymentID, studentID;
    private String studentName, status;
    private Date paymentDate;
    private double amount;

    public FeePayment(int paymentID, int studentID, String studentName,
                      Date paymentDate, double amount, String status) {
        this.paymentID = paymentID;
        this.studentID = studentID;
        this.studentName = studentName;
        this.paymentDate = paymentDate;
        this.amount = amount;
        this.status = status;
    }

    public int getPaymentID() { return paymentID; }
    public int getStudentID() { return studentID; }
    public String getStudentName() { return studentName; }
    public Date getPaymentDate() { return paymentDate; }
    public double getAmount() { return amount; }
    public String getStatus() { return status; }
}