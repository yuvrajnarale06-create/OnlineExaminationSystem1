package com.exam.servlet;

import java.io.*;
import java.sql.*;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import com.exam.util.Db;

@WebServlet("/submitExam")
public class SubmitExamServlet extends HttpServlet {

    protected void doPost(
        HttpServletRequest req,
        HttpServletResponse res
    ) throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if(session == null || session.getAttribute("userId") == null) {
            res.sendRedirect("login.jsp");
            return;
        }

        int score = 0;
        int total = 0;

        try {
            Connection con = Db.getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                "SELECT * FROM questions"
            );

            while(rs.next()) {

                total++;

                int id = rs.getInt("id");

                String answer = req.getParameter("q" + id);

                String correct = rs.getString("correct_option");

                if(answer != null && answer.equals(correct)) {
                    score++;
                }
            }

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO results(student_id,score,total) VALUES(?,?,?)"
            );

            ps.setInt(1, (Integer)session.getAttribute("userId"));
            ps.setInt(2, score);
            ps.setInt(3, total);

            ps.executeUpdate();

            con.close();

            session.setAttribute("score", score);
            session.setAttribute("total", total);

            res.sendRedirect("result.jsp");

        } catch(Exception e) {
            throw new ServletException(e);
        }
    }
}