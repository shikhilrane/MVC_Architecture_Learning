<%@ page import="Model.User" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page isELIgnored="false" %>

<html>
<head>
    <title>My JSP Page</title>
</head>
<body>
    <h2>Welcome ${sessionScope.session_name.name}</h2>

    <%
        User user = (User) session.getAttribute("session_name");
    %>

    <h3>Name : <%= user.getName() %></h3>
    <h3>Email : <%= user.getEmail() %></h3>
    <h3>City : <%= user.getCity() %></h3>

    <form action="logout" method="post">
        <input type="submit" value="Logout" />
    </form>
</body>
</html>
