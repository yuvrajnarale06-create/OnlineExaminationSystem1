package com.exam.servlet;

import java.io.*;
import java.sql.*;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import com.exam.util.Db;

@WebServlet("/exam")
public class ExamServlet extends HttpServlet {

    protected void doGet(
        HttpServletRequest req,
        HttpServletResponse res
    ) throws ServletException, IOException {

        try {
            Connection con = Db.getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                "SELECT * FROM questions"
            );

            req.setAttribute("questions", rs);

            req.getRequestDispatcher("exam.jsp")
               .forward(req, res);

        } catch(Exception e) {
            throw new ServletException(e);
        }
    }
}
