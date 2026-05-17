<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.restaurant.Model.Cart" %>
<%@ page import="com.restaurant.Model.CartItem" %>
<%@ page import="java.util.*" %>

<%
Cart cart = (Cart) session.getAttribute("cart");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Checkout</title>

<style>
body {
    margin: 0;
    font-family: 'Poppins', sans-serif;
    background: #f8f8f8;
}

/* HEADER */
.header {
    background: #ff4d4d;
    color: white;
    padding: 15px 20px;
    font-size: 22px;
    font-weight: bold;
    display: flex;
    justify-content: space-between;
    align-items: center;
    box-shadow: 0 2px 5px rgba(0,0,0,0.1);
}

.header a {
    color: white;
    text-decoration: none;
    font-size: 18px;
}

/* CONTAINER */
.container {
    width: 80%;
    max-width: 900px;
    margin: 20px auto;
}

/* ORDER SUMMARY CARD */
.order-summary {
    background: white;
    padding: 20px;
    border-radius: 12px;
    box-shadow: 0 3px 10px rgba(0,0,0,0.1);
}

.order-summary h2 {
    margin-top: 0;
    margin-bottom: 15px;
    color: #ff4d4d;
    font-size: 22px;
}

.summary-row {
    display: flex;
    justify-content: space-between;
    margin-bottom: 10px;
    font-size: 16px;
}

.summary-total {
    display: flex;
    justify-content: space-between;
    margin-top: 15px;
    padding-top: 10px;
    border-top: 1px solid #eee;
    font-size: 18px;
    font-weight: bold;
}

/* BUTTON */
.place-order-btn {
    width: 100%;
    padding: 12px;
    background: #28a745;
    color: white;
    font-size: 18px;
    border-radius: 8px;
    margin-top: 20px;
    border: none;
    cursor: pointer;
}
</style>
</head>
<body>

<div class="header">
    Checkout
    <a href="cart.jsp">⬅ Back</a>
</div>

<div class="container">

<% if(cart != null && !cart.getItems().isEmpty()) { %>

<div class="order-summary">
    <h2>Order Summary</h2>

    <div class="summary-row">
        <span>Subtotal</span>
        <span>₹<%=cart.getTotalPrice()%></span>
    </div>

    <div class="summary-row">
        <span>Taxes (GST 5%)</span>
        <span>₹<%= (int)(cart.getTotalPrice() * 0.05) %></span>
    </div>

    <div class="summary-row">
        <span>Delivery Charges</span>
        <span>₹50</span>
    </div>

    <div class="summary-total">
        <span>Total</span>
        <span>₹<%= cart.getTotalPrice() + (int)(cart.getTotalPrice() * 0.05) + 50 %></span>
    </div>

    <form action="placeOrder" method="post">
        <button type="submit" class="place-order-btn">Place Order</button>
    </form>
</div>

<% } else { %>
    <div style="text-align:center; margin-top:50px; font-size:20px;">
        🛒 Your cart is empty
    </div>
<% } %>

</div>
</body>
</html>