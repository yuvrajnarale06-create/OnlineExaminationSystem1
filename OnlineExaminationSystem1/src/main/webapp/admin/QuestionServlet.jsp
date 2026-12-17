package com.exam.servlet;

import java.io.*;
import java.sql.*;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import com.exam.util.DB;

@WebServlet("/admin/questions")
public class AdminQuestionServlet extends HttpServlet {

    protected void doPost(
        HttpServletRequest req,
        HttpServletResponse res
    ) throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if(session == null ||
           !"ADMIN".equals(session.getAttribute("role"))) {
            res.sendRedirect("../login.jsp");
            return;
        }

        try {

            Connection con = DB.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO questions(question,option_a,option_b,option_c,option_d,correct_option) VALUES(?,?,?,?,?,?)"
            );

            ps.setString(1,req.getParameter("question"));
            ps.setString(2,req.getParameter("a"));
            ps.setString(3,req.getParameter("b"));
            ps.setString(4,req.getParameter("c"));
            ps.setString(5,req.getParameter("d"));
            ps.setString(6,req.getParameter("correct"));

            ps.executeUpdate();

            con.close();

            res.sendRedirect("../admin/dashboard.jsp");

        } catch(Exception e) {
            throw new ServletException(e);
        }
    }
}