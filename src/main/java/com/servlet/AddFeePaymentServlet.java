package com.servlet;

import com.dao.FeePaymentDAO;
import com.model.FeePayment;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Date;

@WebServlet("/AddFeePaymentServlet")
public class AddFeePaymentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        res.setContentType("text/html");

        try {
            // 🔹 Get parameters
            String studentIdStr = req.getParameter("studentID");
            String name = req.getParameter("studentName");
            String dateStr = req.getParameter("paymentDate");
            String amountStr = req.getParameter("amount");
            String status = req.getParameter("status");

            // 🔴 VALIDATION (Server-side)
            if (studentIdStr == null || studentIdStr.isEmpty()) {
                res.getWriter().println("<h3>Student ID is required!</h3>");
                return;
            }

            int studentID = Integer.parseInt(studentIdStr);

            if (studentID <= 0) {
                res.getWriter().println("<h3>Invalid Student ID!</h3>");
                return;
            }

            if (name == null || name.trim().isEmpty()) {
                res.getWriter().println("<h3>Student Name is required!</h3>");
                return;
            }

            if (dateStr == null || dateStr.isEmpty()) {
                res.getWriter().println("<h3>Payment Date is required!</h3>");
                return;
            }

            if (amountStr == null || amountStr.isEmpty()) {
                res.getWriter().println("<h3>Amount is required!</h3>");
                return;
            }

            double amount = Double.parseDouble(amountStr);

            if (amount < 0) {
                res.getWriter().println("<h3>Amount cannot be negative!</h3>");
                return;
            }

            // 🔹 Convert date
            Date paymentDate = Date.valueOf(dateStr);

            // 🔹 Create object
            FeePayment f = new FeePayment(
                    0, // AUTO_INCREMENT
                    studentID,
                    name,
                    paymentDate,
                    amount,
                    status
            );

            // 🔹 DAO call
            FeePaymentDAO dao = new FeePaymentDAO();
            dao.addFee(f);

            // ✅ Pass data to JSP
            req.setAttribute("studentID", studentID);
            req.setAttribute("studentName", name);
            req.setAttribute("paymentDate", paymentDate);
            req.setAttribute("amount", amount);
            req.setAttribute("status", status);

            // ✅ Forward to success page
            req.getRequestDispatcher("success.jsp").forward(req, res);

        } catch (NumberFormatException e) {
            res.getWriter().println("<h3>Invalid numeric value!</h3>");
        } catch (Exception e) {
            res.getWriter().println("<h3>Error: " + e.getMessage() + "</h3>");
        }
    }
}