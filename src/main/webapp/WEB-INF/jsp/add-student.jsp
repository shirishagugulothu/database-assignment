<html>
<head><title>Add Student</title></head>
<body>
    <h2>Add New Entry</h2>
    <form action="/save" method="post">
        Name: <input type="text" name="name" required/><br><br>
        Email: <input type="email" name="email" required/><br><br>
        Course ID (Enter number): <input type="number" name="course.id" required/><br><br>
        <button type="submit">Save Student</button>
    </form>
    <br>
    <a href="/list">Back to List</a>
</body>
</html>