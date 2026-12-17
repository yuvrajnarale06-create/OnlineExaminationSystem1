<%@ page import="java.sql.*" %>

<html>
<head>
<title>Online Exam</title>
<link rel="stylesheet" href="style.css">
</head>

<body>

<h1>Online Examination</h1>

<form action="submitExam" method="post">

<%
ResultSet rs = (ResultSet)request.getAttribute("questions");

while(rs.next()) {
%>

<h3>
<%= rs.getString("question") %>
</h3>

<input type="radio"
name="q<%=rs.getInt("id")%>"
value="A" required>

<%=rs.getString("option_a")%>
<br>

<input type="radio"
name="q<%=rs.getInt("id")%>"
value="B">

<%=rs.getString("option_b")%>
<br>

<input type="radio"
name="q<%=rs.getInt("id")%>"
value="C">

<%=rs.getString("option_c")%>
<br>

<input type="radio"
name="q<%=rs.getInt("id")%>"
value="D">

<%=rs.getString("option_d")%>

<hr>

<%
}
%>

<button type="submit">Submit Exam</button>

</form>

</body>
</html>