<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head><title>Student List</title></head>
<body>
    <h1>Student Management System</h1>
    <table border="1">
        <tr>
            <th>ID</th>
            <th>Full Name</th>
            <th>Email</th>
            <th>Actions</th>
        </tr>
        <c:forEach var="s" items="${allStudents}">
            <tr>
                <td>${s.id}</td>
                <td>${s.name}</td>
                <td>${s.email}</td>
                <td><a href="/edit/${s.id}">Change Info</a></td>
            </tr>
        </c:forEach>
    </table>
    <br/>
    <a href="/add">Add a New Student</a>
</body>
</html>