
package com.exam.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.exam.util.Db;

@WebServlet("/admin//questions")
public class AdminQuestionServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req,
            HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null ||
            !"ADMIN".equals(session.getAttribute("role"))) {

            res.sendRedirect("../login.jsp");
            return;
        }

        String question = req.getParameter("question");
        String a = req.getParameter("a");
        String b = req.getParameter("b");
        String c = req.getParameter("c");
        String d = req.getParameter("d");
        String correct = req.getParameter("correct");

        try {
            Connection con = Db.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO questions " +
                "(question, option_a, option_b, option_c, option_d, correct_option) " +
                "VALUES (?, ?, ?, ?, ?, ?)"
            );

            ps.setString(1, question);
            ps.setString(2, a);
            ps.setString(3, b);
            ps.setString(4, c);
            ps.setString(5, d);
            ps.setString(6, correct);

            ps.executeUpdate();

            ps.close();
            con.close();

            res.sendRedirect("../admin/dashboard.jsp");

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
