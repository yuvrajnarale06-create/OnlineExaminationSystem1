
<%@ page import="com.exam.servlet.Question" %>

<%
    if (session.getAttribute("role") == null ||
        !"ADMIN".equals(session.getAttribute("role"))) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    Question q = (Question) request.getAttribute("q");

    if (q == null) {
        response.sendError(404, "Question not found");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Edit Question</title>
    <link rel="stylesheet"
          href="<%=request.getContextPath()%>/style.css">
</head>
<body>

<h1>Edit Examination Question</h1>

<form action="<%=request.getContextPath()%>/admin/updateQuestion"
      method="post">

    <input type="hidden" name="id"
           value="<%=q.getId()%>">

    <label>Subject:</label>
    <input type="text" name="subject"
           value="<%=q.getSubject()%>" required>

    <br><br>

    <label>Question:</label>
    <textarea name="question" required><%=q.getQuestion()%></textarea>

    <br><br>

    <label>Option A:</label>
    <input type="text" name="option1"
           value="<%=q.getOption1()%>" required>

    <br><br>

    <label>Option B:</label>
    <input type="text" name="option2"
           value="<%=q.getOption2()%>" required>

    <br><br>

    <label>Option C:</label>
    <input type="text" name="option3"
           value="<%=q.getOption3()%>" required>

    <br><br>

    <label>Option D:</label>
    <input type="text" name="option4"
           value="<%=q.getOption4()%>" required>

    <br><br>

    <label>Correct Answer:</label>

    <select name="correct_answer" required>
        <option value="A" <%= "A".equals(q.getCorrectAnswer()) ? "selected" : "" %>>A</option>
        <option value="B" <%= "B".equals(q.getCorrectAnswer()) ? "selected" : "" %>>B</option>
        <option value="C" <%= "C".equals(q.getCorrectAnswer()) ? "selected" : "" %>>C</option>
        <option value="D" <%= "D".equals(q.getCorrectAnswer()) ? "selected" : "" %>>D</option>
    </select>

    <br><br>

    <button type="submit">Update Question</button>

</form>

<br>

<a href="<%=request.getContextPath()%>/admin/questions">
    Back to Questions
</a>

</body>
</html>
