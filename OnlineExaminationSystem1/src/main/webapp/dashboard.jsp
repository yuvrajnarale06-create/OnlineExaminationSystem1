
<form action="<%=request.getContextPath()%>/admin//questions"
      method="post">

Question:
<input type="text" name="question" required>

<br><br>

Option A:
<input type="text" name="a" required>

<br><br>

Option B:
<input type="text" name="b" required>

<br><br>

Option C:
<input type="text" name="c" required>

<br><br>

Option D:
<input type="text" name="d" required>

<br><br>

Correct Option:
<select name="correct">
    <option value="A">A</option>
    <option value="B">B</option>
    <option value="C">C</option>
    <option value="D">D</option>
</select>

<br><br>

<button type="submit">Add Question</button>

</form>