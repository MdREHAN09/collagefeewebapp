package com.servlet;

import com.dao.FeePaymentDAO;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/ReportServlet")
public class ReportServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req,HttpServletResponse res)
    throws ServletException,IOException{

        try{
            String type=req.getParameter("type");
            FeePaymentDAO dao=new FeePaymentDAO();

            if("overdue".equals(type)){
                req.setAttribute("data",dao.getOverdue());
            }else{
                req.setAttribute("data",dao.getAll());
            }

            req.getRequestDispatcher("report_result.jsp").forward(req,res);

        }catch(Exception e){
            res.getWriter().println(e.getMessage());
        }
    }

    protected void doPost(HttpServletRequest req,HttpServletResponse res)
    throws ServletException,IOException{

        try{
            String from=req.getParameter("fromDate");
            String to=req.getParameter("toDate");

            FeePaymentDAO dao=new FeePaymentDAO();

            req.setAttribute("data",dao.getByDate(from,to));
            req.getRequestDispatcher("report_result.jsp").forward(req,res);

        }catch(Exception e){
            res.getWriter().println(e.getMessage());
        }
    }
}