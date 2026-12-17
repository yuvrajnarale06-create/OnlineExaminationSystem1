<%
if(session.getAttribute("userId") == null) {
    response.sendRedirect("login.jsp");
    return;
}

Integer score = (Integer)session.getAttribute("score");
Integer total = (Integer)session.getAttribute("total");

if(score == null || total == null) {
    response.sendRedirect("exam");
    return;
}
%>

<html>
<head>
<title>Exam Result</title>
<link rel="stylesheet" href="style.css">
</head>

<body>

<h1>Exam Result</h1>

<h2>Your Score</h2>

<h1><%=score%> / <%=total%></h1>

<h3>
Percentage:
<%= total == 0 ? 0 : (score * 100 / total) %>%
</h3>

<a href="logout">Logout</a>

</body>
</html>