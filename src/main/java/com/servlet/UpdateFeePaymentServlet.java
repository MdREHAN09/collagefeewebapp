package com.servlet;

import com.dao.FeePaymentDAO;
import com.model.FeePayment;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/UpdateFeePaymentServlet")
public class UpdateFeePaymentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        try {
            int id = Integer.parseInt(req.getParameter("paymentID"));
            String name = req.getParameter("studentName");
            double amount = Double.parseDouble(req.getParameter("amount"));
            String status = req.getParameter("status");

            if (amount < 0) {
                res.getWriter().println("Amount cannot be negative");
                return;
            }

            FeePaymentDAO dao = new FeePaymentDAO();

            // 🔹 UPDATE
            dao.update(id, name, amount, status);

            // 🔹 FETCH UPDATED
            FeePayment updated = dao.getById(id);

            req.setAttribute("data", updated);
            req.getRequestDispatcher("update_success.jsp").forward(req, res);

        } catch (Exception e) {
            res.getWriter().println(e.getMessage());
        }
    }
}