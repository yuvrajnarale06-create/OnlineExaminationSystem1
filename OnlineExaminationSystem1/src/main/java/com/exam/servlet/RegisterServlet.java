
package com.exam.servlet;

import java.io.*;
import java.sql.*;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import com.exam.util.Db;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(
        HttpServletRequest req,
        HttpServletResponse res
    ) throws ServletException, IOException {

        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        String sql = "INSERT INTO users(name,email,password,role) "
                   + "VALUES(?,?,?,'STUDENT')";

        try (
            Connection con = Db.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);

            int result = ps.executeUpdate();

            if (result > 0) {
                res.sendRedirect("login.jsp");
            } else {
                res.getWriter().println("Registration unsuccessful");
            }

        } catch (SQLException e) {

            e.printStackTrace();

            res.setContentType("text/plain");
            res.getWriter().println("Database Error: " + e.getMessage());

        } catch (Exception e) {

            e.printStackTrace();

            res.setContentType("text/plain");
            res.getWriter().println("Registration Error: " + e.getMessage());
        }
    }
}


