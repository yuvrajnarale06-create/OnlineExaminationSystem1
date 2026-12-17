<%@ page import="java.sql.*" %>
<%@ page import="com.exam.util.Db" %>

<%
if(session.getAttribute("role")==null ||
   !"ADMIN".equals(session.getAttribute("role"))) {
    response.sendRedirect("../login.jsp");
    return;
}
%>

<html>
<head>
<link rel="stylesheet" href="../style.css">
</head>
<body>

<h1>Admin Dashboard</h1>

<h2>Add Questions</h2>

<form action="../admin/questions" method="post">

Question:
<input name="question" required>
<br><br>

Option A:
<input name="a" required>
<br><br>

Option B:
<input name="b" required>
<br><br>

Option C:
<input name="c" required>
<br><br>

Option D:
<input name="d" required>
<br><br>

Correct Option:
<select name="correct">
<option>A</option>
<option>B</option>
<option>C</option>
<option>D</option>
</select>

<br><br>

<button type="submit">Add Question</button>

</form>

</body>
</html>