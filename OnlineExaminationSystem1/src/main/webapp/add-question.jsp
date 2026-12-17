<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%
    if (session.getAttribute("role") == null ||
        !"ADMIN".equals(session.getAttribute("role"))) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Add Question</title>
    <link rel="stylesheet"
          href="<%=request.getContextPath()%>/style.css">
</head>
<body>

<h1>Add Examination Question</h1>

<form action="<%=request.getContextPath()%>/admin/addQuestion"
      method="post">

    <label>Subject:</label>
    <input type="text" name="subject" required>
    <br><br>

    <label>Question:</label>
    <textarea name="question" required></textarea>
    <br><br>

    <label>Option A:</label>
    <input type="text" name="option1" required>
    <br><br>

    <label>Option B:</label>
    <input type="text" name="option2" required>
    <br><br>

    <label>Option C:</label>
    <input type="text" name="option3" required>
    <br><br>

    <label>Option D:</label>
    <input type="text" name="option4" required>
    <br><br>

    <label>Correct Answer:</label>

    <select name="correct_answer" required>
        <option value="">Select Answer</option>
        <option value="A">Option A</option>
        <option value="B">Option B</option>
        <option value="C">Option C</option>
        <option value="D">Option D</option>
    </select>

    <br><br>

    <button type="submit">Save Question</button>

</form>

<br>

<a href="<%=request.getContextPath()%>/admin/dashboard">
    Back to Dashboard
</a>

</body>
</html>