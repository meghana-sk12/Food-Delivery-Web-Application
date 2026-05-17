<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register</title>

<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;600;700&display=swap" rel="stylesheet">

<style>
body {
    margin: 0;
    font-family: 'Poppins', sans-serif;
    background: linear-gradient(135deg, #f6f7fb, #e9ecf5);
    height: 100vh;
    display: flex;
    justify-content: center;
    align-items: center;
}

/* CARD */
.container {
    background: white;
    padding: 30px;
    border-radius: 18px;
    width: 380px;
    box-shadow: 0 10px 30px rgba(0,0,0,0.08);
    animation: fadeIn 0.5s ease-in-out;
}

/* TITLE */
h2 {
    text-align: center;
    color: #ff4d4d;
    margin-bottom: 20px;
    font-weight: 700;
}

/* INPUTS */
input, textarea {
    width: 100%;
    padding: 12px;
    margin: 10px 0;
    border-radius: 10px;
    border: 1px solid #ddd;
    outline: none;
    font-size: 14px;
    transition: 0.3s;
}

input:focus, textarea:focus {
    border-color: #ff4d4d;
    box-shadow: 0 0 6px rgba(255,77,77,0.2);
}

/* BUTTON */
button {
    width: 100%;
    padding: 12px;
    border: none;
    border-radius: 10px;
    background: #ff4d4d;
    color: white;
    font-size: 16px;
    font-weight: 600;
    cursor: pointer;
    transition: 0.3s;
}

button:hover {
    background: #e63e3e;
    transform: translateY(-2px);
}

/* MESSAGE */
.msg {
    text-align: center;
    font-size: 14px;
    margin-bottom: 10px;
}

/* LOGIN LINK */
a {
    color: #ff4d4d;
    text-decoration: none;
    font-weight: 600;
}

a:hover {
    text-decoration: underline;
}

/* ANIMATION */
@keyframes fadeIn {
    from {opacity: 0; transform: translateY(20px);}
    to {opacity: 1; transform: translateY(0);}
}
</style>

</head>

<body>

<div class="container">

    <h2>Create Account</h2>

    <!-- Error message -->
    <%
    String error = request.getParameter("error");
    if("UserExists".equals(error)){
    %>
        <p class="msg" style="color:red;">User already exists!</p>
    <%
    }
    %>

    <form action="register" method="post">

        <input type="text" name="username" placeholder="Username" required>

        <input type="email" name="email" placeholder="Email" required>

        <input type="password" name="password" placeholder="Password" required minlength="6">

        <input type="text" name="phone" placeholder="Phone Number" required pattern="[0-9]{10}">

        <textarea name="address" placeholder="Address" rows="3" required></textarea>

        <button type="submit">Register</button>

    </form>

    <p style="text-align:center; margin-top:10px;">
        Already have an account? <a href="login.jsp">Login</a>
    </p>

</div>

</body>
</html>