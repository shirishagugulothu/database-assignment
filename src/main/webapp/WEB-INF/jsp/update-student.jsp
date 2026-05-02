<html>
<head><title>Update Student</title></head>
<body>
    <h2>Update Student Details</h2>
    <form action="/save" method="post">
        <input type="hidden" name="id" value="${student.id}" />
        
        Name: <input type="text" name="name" value="${student.name}" /><br><br>
        Email: <input type="email" name="email" value="${student.email}" /><br><br>
        Course ID: <input type="number" name="course.id" value="${student.course.id}" /><br><br>
        
        <button type="submit">Update Now</button>
    </form>
    <br>
    <a href="/list">Cancel</a>
</body>
</html>