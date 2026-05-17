<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.restaurant.Model.Cart" %>
<%@ page import="com.restaurant.Model.CartItem" %>
<%@ page import="java.util.*" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Your Cart</title>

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
    border-bottom-left-radius: 10px;
    border-bottom-right-radius: 10px;
    position: sticky;
    top: 0;
    z-index: 100;
    gap: 10px;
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

/* CARD STYLE */
.cart-card {
    background: white;
    padding: 15px 20px;
    margin-bottom: 15px;
    border-radius: 12px;
    display: flex;
    justify-content: space-between;
    align-items: center;
    box-shadow: 0 2px 10px rgba(0,0,0,0.1);
    flex-wrap: wrap;
}

/* ITEM INFO */
.item-info {
    flex: 1;
}

.item-name {
    font-size: 18px;
    font-weight: bold;
}

.price {
    color: #ff4d4d;
    font-weight: bold;
    margin-top: 5px;
}

/* BUTTONS */
button {
    padding: 6px 12px;
    border: none;
    border-radius: 5px;
    cursor: pointer;
    font-weight: bold;
}

.update-btn {
    background: #ffa500;
    color: white;
    margin-right: 5px;
}

.remove-btn {
    background: #ff4d4d;
    color: white;
}

.add-more-btn {
    background: #ff4d4d;
    color: white;
    padding: 10px 20px;
    margin-bottom: 15px;
    text-decoration: none;
    display: inline-block;
    border-radius: 8px;
    font-size: 16px;
}

.checkout-btn {
    width: 100%;
    padding: 12px;
    background: #28a745;
    color: white;
    font-size: 18px;
    border-radius: 8px;
    margin-top: 20px;
    border: none;
}

/* TOTAL */
.total-box {
    text-align: right;
    font-size: 20px;
    font-weight: bold;
    margin-top: 10px;
}

/* EMPTY */
.empty {
    text-align: center;
    margin-top: 50px;
    font-size: 20px;
}
</style>
</head>

<body>

<div class="header">
    🛒 Your Cart
    <a href="menu?restaurant_id=1">⬅ Back</a>
</div>

<div class="container">

<%
Cart cart = (Cart) session.getAttribute("cart");

if(cart != null && !cart.getItems().isEmpty()){
%>

<a href="menu?restaurant_id=1" class="add-more-btn">➕ Add More Items</a>

<%
for(CartItem item : cart.getItems().values()){
%>

<div class="cart-card">

    <div class="item-info">
        <div class="item-name"><%=item.getItemName()%></div>
        <div class="price">₹<%=item.getPrice()%></div>
    </div>

    <div class="actions">
        <!-- UPDATE -->
        <form action="cart" method="post" style="display:inline;">
            <input type="hidden" name="menuId" value="<%=item.getMenuId()%>">
            <input type="number" name="quantity" value="<%=item.getQuantity()%>" style="width:50px;">
            <input type="hidden" name="action" value="update">
            <button class="update-btn">Update</button>
        </form>

        <!-- REMOVE -->
        <form action="cart" method="post" style="display:inline;">
            <input type="hidden" name="menuId" value="<%=item.getMenuId()%>">
            <input type="hidden" name="action" value="delete">
            <button class="remove-btn">Remove</button>
        </form>
    </div>

</div>

<% } %>

<div class="total-box">
    Total: ₹<%=cart.getTotalPrice()%>
</div>

<a href="checkout.jsp">
    <button class="checkout-btn">Proceed to Checkout</button>
</a>

<% } else { %>

<div class="empty">
    🛒 Your cart is empty
</div>

<a href="menu?restaurant_id=1" class="add-more-btn">➕ Add Items</a>

<% } %>

</div>

</body>
</html>