package com.exam.servlet;

import java.io.*;
import java.sql.*;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import com.exam.util.Db;

@WebServlet("/admin/deleteQuestion")
public class DeleteQuestionServlet extends HttpServlet {

    protected void doGet(
        HttpServletRequest req,
        HttpServletResponse res
    ) throws ServletException, IOException {

        try {
            int id = Integer.parseInt(req.getParameter("id"));

            Connection con = Db.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "DELETE FROM questions WHERE id=?"
            );

            ps.setInt(1, id);
            ps.executeUpdate();

            con.close();

            res.sendRedirect("dashboard.jsp");

        } catch(Exception e) {
            e.printStackTrace();
            res.getWriter().println("Delete Failed");
        }
    }
}