package com.exam.servlet;

import java.io.*;
import java.sql.*;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import com.exam.util.Db;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    protected void doPost(
        HttpServletRequest req,
        HttpServletResponse res
    ) throws ServletException, IOException {

        String email = req.getParameter("email");
        String password = req.getParameter("password");

        try {

            Connection con = Db.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM users WHERE email=? AND password=?"
            );

            ps.setString(1,email);
            ps.setString(2,password);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                HttpSession session = req.getSession();

                session.setAttribute("userId",rs.getInt("id"));
                session.setAttribute("userName",rs.getString("name"));
                session.setAttribute("role",rs.getString("role"));

                if(rs.getString("role").equals("ADMIN")) {
                    res.sendRedirect("admin/dashboard.jsp");
                } else {
                    res.sendRedirect("exam");
                }

            } else {
                res.getWriter().println("Invalid Login");
            }

            con.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}