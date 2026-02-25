<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Student Result</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        .container { max-width: 600px; margin: auto; }
        .message { margin-bottom: 20px; color: #d9534f; }
        table { border-collapse: collapse; width: 100%; margin-top: 10px; }
        th, td { border: 1px solid #ccc; padding: 8px; text-align: left; }
        th { background-color: #f2f2f2; }
        a { display: inline-block; margin-top: 15px; }
    </style>
</head>
<body>
<div class="container">
    <h1>Result</h1>

    <%
        String message = (String) request.getAttribute("message");
        if (message != null) {
    %>
    <p class="message"><%= message %></p>
    <%
        }

        Object studentId = request.getAttribute("studentId");
        if (studentId != null) {
            Object studentName = request.getAttribute("studentName");
            Object studentAge = request.getAttribute("studentAge");
            Object studentGrade = request.getAttribute("studentGrade");
    %>
    <h2>Student Details</h2>
    <table>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Age</th>
            <th>Grade</th>
        </tr>
        <tr>
            <td><%= studentId %></td>
            <td><%= studentName %></td>
            <td><%= studentAge %></td>
            <td><%= studentGrade %></td>
        </tr>
    </table>
    <h3>Photo</h3>
    <img src="studentPhoto?id=<%= studentId %>" alt="Student photo" style="max-width:200px;max-height:200px;object-fit:cover;">
    <%
        }
    %>

    <a href="insert.html">Insert Student</a> |
    <a href="search.html">Search Student</a> |
    <a href="update.html">Update Student</a> |
    <a href="delete.html">Delete Student</a>
</div>
</body>
</html>
