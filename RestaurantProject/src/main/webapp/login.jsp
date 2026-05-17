<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>

<style>
body {
    font-family: Arial;
    background: #f5f5f5;
    display: flex;
    justify-content: center;
    align-items: center;
    height: 100vh;
}

.login-box {
    background: white;
    padding: 25px;
    border-radius: 10px;
    box-shadow: 0 2px 10px rgba(0,0,0,0.2);
    width: 300px;
}

input {
    width: 100%;
    padding: 10px;
    margin: 10px 0;
}

button {
    width: 100%;
    padding: 10px;
    background: #ff4d4d;
    color: white;
    border: none;
    border-radius: 5px;
}

.msg {
    text-align: center;
}
</style>
</head>

<body>

<div class="login-box">
    <h2>Login</h2>

    <!-- Success message -->
    <%
    String msg = request.getParameter("msg");
    if("RegisteredSuccess".equals(msg)){
    %>
        <p class="msg" style="color:green;">Registered successfully! Please login.</p>
    <%
    }
    %>

    <!-- Error message -->
    <%
    String error = request.getParameter("error");
    if("InvalidCredentials".equals(error)){
    %>
        <p class="msg" style="color:red;">Invalid username or password</p>
    <%
    }
    %>

    <form action="login" method="post">
        <input type="text" name="username" placeholder="Username" required>
        <input type="password" name="password" placeholder="Password" required>

        <button type="submit">Login</button>
    </form>

    <p style="text-align:center;">
        New user? <a href="register.jsp">Register here</a>
    </p>
</div>

</body>
</html>