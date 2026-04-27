package com.dao;

import com.model.FeePayment;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FeePaymentDAO {

    private Connection con;

    // 🔗 DB Connection
    public FeePaymentDAO() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/college_fee",
                "root",
                "root"
        );
    }

    // ➕ ADD
    public void addFee(FeePayment f) throws Exception {

        if (f.getAmount() < 0)
            throw new Exception("Amount cannot be negative");

        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO FeePayments(StudentID,StudentName,PaymentDate,Amount,Status) VALUES(?,?,?,?,?)"
        );

        ps.setInt(1, f.getStudentID());
        ps.setString(2, f.getStudentName());
        ps.setDate(3, f.getPaymentDate());
        ps.setDouble(4, f.getAmount());
        ps.setString(5, f.getStatus());

        ps.executeUpdate();
    }

    // 📋 GET ALL
    public List<FeePayment> getAll() throws Exception {

        List<FeePayment> list = new ArrayList<>();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM FeePayments");

        while (rs.next()) {
            list.add(new FeePayment(
                    rs.getInt("PaymentID"),
                    rs.getInt("StudentID"),
                    rs.getString("StudentName"),
                    rs.getDate("PaymentDate"),
                    rs.getDouble("Amount"),
                    rs.getString("Status")
            ));
        }
        return list;
    }

    // 🔍 GET BY ID
    public FeePayment getById(int id) throws Exception {

        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM FeePayments WHERE PaymentID=?"
        );
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return new FeePayment(
                    rs.getInt("PaymentID"),
                    rs.getInt("StudentID"),
                    rs.getString("StudentName"),
                    rs.getDate("PaymentDate"),
                    rs.getDouble("Amount"),
                    rs.getString("Status")
            );
        }
        return null;
    }

    // ❌ DELETE
    public void delete(int id) throws Exception {

        PreparedStatement ps = con.prepareStatement(
                "DELETE FROM FeePayments WHERE PaymentID=?"
        );
        ps.setInt(1, id);
        ps.executeUpdate();
    }

    // ✏️ UPDATE
    public void update(int id, String name, double amt, String status) throws Exception {

        if (amt < 0)
            throw new Exception("Negative amount not allowed");

        PreparedStatement ps = con.prepareStatement(
                "UPDATE FeePayments SET StudentName=?, Amount=?, Status=? WHERE PaymentID=?"
        );

        ps.setString(1, name);
        ps.setDouble(2, amt);
        ps.setString(3, status);
        ps.setInt(4, id);

        ps.executeUpdate();
    }

    // 🚨 OVERDUE REPORT
    public List<FeePayment> getOverdue() throws Exception {

        List<FeePayment> list = new ArrayList<>();

        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM FeePayments WHERE Status='Overdue'"
        );

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            list.add(new FeePayment(
                    rs.getInt("PaymentID"),
                    rs.getInt("StudentID"),
                    rs.getString("StudentName"),
                    rs.getDate("PaymentDate"),
                    rs.getDouble("Amount"),
                    rs.getString("Status")
            ));
        }
        return list;
    }

    // 📅 DATE RANGE REPORT (FIXED)
    public List<FeePayment> getByDate(String from, String to) throws Exception {

        List<FeePayment> list = new ArrayList<>();

        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM FeePayments WHERE PaymentDate BETWEEN ? AND ?"
        );

        // ✅ Convert String → SQL Date
        ps.setDate(1, Date.valueOf(from));
        ps.setDate(2, Date.valueOf(to));

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            list.add(new FeePayment(
                    rs.getInt("PaymentID"),
                    rs.getInt("StudentID"),
                    rs.getString("StudentName"),
                    rs.getDate("PaymentDate"),
                    rs.getDouble("Amount"),
                    rs.getString("Status")
            ));
        }
        return list;
    }
}