<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<html>
<body>
<%
    String user = (String) session.getAttribute("username");
    if (user == null) {
        response.sendRedirect("login.jsp"); // Protect page from direct access
        return;
    }
%>
    <h2>Welcome, <%= user %>!</h2>
    <p>Login successful using JDBC</p>
    <a href="logout">Logout</a>
</body>
</html>