
package com.exam.servlet;

import java.io.IOException;
import java.sql.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.exam.util.Db;

@WebServlet("/admin/updateQuestion")
public class UpdateQuestionServlet extends HttpServlet {

    private boolean isAdmin(HttpServletRequest req) {
        HttpSession session = req.getSession(false);

        return session != null &&
               "ADMIN".equals(session.getAttribute("role"));
    }

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse res)
            throws ServletException, IOException {

        if (!isAdmin(req)) {
            res.sendError(403);
            return;
        }

        int id = Integer.parseInt(req.getParameter("id"));

        String sql = "SELECT * FROM questions WHERE id=?";

        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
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

                    req.setAttribute("q", q);

                    req.getRequestDispatcher(
                        "/admin/edit-question.jsp"
                    ).forward(req, res);

                } else {
                    res.sendError(404, "Question not found");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            res.sendError(500);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse res)
            throws ServletException, IOException {

        if (!isAdmin(req)) {
            res.sendError(403);
            return;
        }

        int id = Integer.parseInt(req.getParameter("id"));

        String sql = "UPDATE questions SET question=?, option1=?, "
            + "option2=?, option3=?, option4=?, "
            + "correct_answer=?, subject=? WHERE id=?";

        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, req.getParameter("question"));
            ps.setString(2, req.getParameter("option1"));
            ps.setString(3, req.getParameter("option2"));
            ps.setString(4, req.getParameter("option3"));
            ps.setString(5, req.getParameter("option4"));
            ps.setString(6, req.getParameter("correct_answer"));
            ps.setString(7, req.getParameter("subject"));
            ps.setInt(8, id);

            ps.executeUpdate();

            res.sendRedirect(
                req.getContextPath() + "/admin/questions"
            );

        } catch (SQLException e) {
            e.printStackTrace();
            res.sendError(500, "Unable to update question");
        }
    }
}
