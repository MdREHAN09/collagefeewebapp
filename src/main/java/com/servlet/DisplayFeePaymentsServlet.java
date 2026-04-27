package com.servlet;

import com.dao.FeePaymentDAO;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet("/DisplayFeePaymentsServlet")
public class DisplayFeePaymentsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        try {
            req.setAttribute("data", new FeePaymentDAO().getAll());
            req.getRequestDispatcher("feepaymentdisplay.jsp").forward(req, res);
        } catch (Exception e) {
            res.getWriter().println(e.getMessage());
        }
    }
}