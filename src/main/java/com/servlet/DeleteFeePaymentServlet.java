package com.servlet;

import com.dao.FeePaymentDAO;
import com.model.FeePayment;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/DeleteFeePaymentServlet")
public class DeleteFeePaymentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        try {
            int id = Integer.parseInt(req.getParameter("paymentID"));

            FeePaymentDAO dao = new FeePaymentDAO();

            // 🔹 GET BEFORE DELETE
            FeePayment deleted = dao.getById(id);

            if (deleted == null) {
                res.getWriter().println("<h3>Record Not Found!</h3>");
                return;
            }

            // 🔹 DELETE
            dao.delete(id);

            // 🔹 FORWARD DATA
            req.setAttribute("data", deleted);
            req.getRequestDispatcher("delete_success.jsp").forward(req, res);

        } catch (Exception e) {
            res.getWriter().println(e.getMessage());
        }
    }
}