
<%@ page import="java.util.List" %>
<%@ page import="com.exam.servlet.Question" %>

<%
    if (session.getAttribute("role") == null ||
        !"ADMIN".equals(session.getAttribute("role"))) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    List<Question> questions =
        (List<Question>) request.getAttribute("questions");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Manage Questions</title>
    <link rel="stylesheet"
          href="<%=request.getContextPath()%>/style.css">
</head>
<body>

<h1>Manage Examination Questions</h1>

<a href="<%=request.getContextPath()%>/admin/add-question.jsp">
    Add New Question
</a>

<br><br>

<table border="1" cellpadding="10" cellspacing="0">

<tr>
    <th>ID</th>
    <th>Subject</th>
    <th>Question</th>
    <th>Option A</th>
    <th>Option B</th>
    <th>Option C</th>
    <th>Option D</th>
    <th>Correct Answer</th>
    <th>Actions</th>
</tr>

<%
if (questions != null) {
    for (Question q : questions) {
%>

<tr>
    <td><%=q.getId()%></td>
    <td><%=q.getSubject()%></td>
    <td><%=q.getQuestion()%></td>
    <td><%=q.getOption1()%></td>
    <td><%=q.getOption2()%></td>
    <td><%=q.getOption3()%></td>
    <td><%=q.getOption4()%></td>
    <td><%=q.getCorrectAnswer()%></td>

    <td>
        <a href="<%=request.getContextPath()%>/admin/updateQuestion?id=<%=q.getId()%>">
            Edit
        </a>

        <form action="<%=request.getContextPath()%>/admin/deleteQuestion"
              method="post">

            <input type="hidden" name="id"
                   value="<%=q.getId()%>">

            <button type="submit"
                    onclick="return confirm('Delete this question?')">
                Delete
            </button>

        </form>
    </td>
</tr>

<%
    }
}
%>

</table>

<br>

<a href="<%=request.getContextPath()%>/admin/dashboard">
    Back to Dashboard
</a>

</body>
</html>
