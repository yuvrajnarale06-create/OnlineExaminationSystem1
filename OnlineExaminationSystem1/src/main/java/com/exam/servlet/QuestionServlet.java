
package com.exam.servlet;

import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.exam.util.Db;

@WebServlet("/admin/questions")
public class QuestionServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null ||
            !"ADMIN".equals(session.getAttribute("role"))) {
            res.sendError(403, "Access denied");
            return;
        }

        List<Question> questions = new ArrayList<>();

        String sql = "SELECT * FROM questions ORDER BY id DESC";

        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Question q = new Question();

                q.setId(rs.getInt("id"));
                q.setQuestion(rs.getString("question"));
                q.setOption1(rs.getString("option1"));
                q.setOption2(rs.getString("option2"));
                q.setOption3(rs.getString("option3"));
                q.setOption4(rs.getString("option4"));
                q.setCorrectAnswer(
                    rs.getString("correct_answer")
                );
                q.setSubject(rs.getString("subject"));

                questions.add(q);
            }

            req.setAttribute("questions", questions);

            req.getRequestDispatcher(
                "/admin/questions.jsp"
            ).forward(req, res);

        } catch (SQLException e) {
            e.printStackTrace();
            res.sendError(500, "Unable to load questions");
        }
    }
}
