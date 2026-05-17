<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.restaurant.Model.Menu" %>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Food Menu</title>

<style>
body {
    margin: 0;
    font-family: 'Poppins', sans-serif;
    background: #f4f6f9;
    color: #333;
}

/* HEADER */
header {
    text-align: center;
    padding: 20px;
    font-size: 30px;
    font-weight: bold;
    color: #ff4d4d;
    background: white;
    box-shadow: 0 2px 10px rgba(0,0,0,0.08);
}

/* GRID CONTAINER */
.container {
    display: grid;
    grid-template-columns: repeat(auto-fit, minmax(230px, 1fr));
    gap: 20px;
    padding: 20px;
}

/* CATEGORY TITLE */
.category-title {
    width: 100%;
    grid-column: 1 / -1;
    font-size: 20px;
    font-weight: 700;
    color: #222;
    margin-top: 25px;
    padding-left: 5px;
    border-left: 5px solid #ff4d4d;
}

/* CARD */
.card {
    background: white;
    border-radius: 16px;
    overflow: hidden;
    box-shadow: 0 4px 12px rgba(0,0,0,0.08);
    transition: all 0.3s ease;
    cursor: pointer;
}

.card:hover {
    transform: translateY(-6px);
    box-shadow: 0 8px 20px rgba(0,0,0,0.15);
}

/* IMAGE */
.card img {
    width: 100%;
    height: 180px;
    object-fit: cover;
    display: block;
}

/* CONTENT */
.card-content {
    padding: 15px;
}

/* TITLE */
.title {
    font-size: 18px;
    font-weight: 600;
    margin-bottom: 5px;
}

/* PRICE */
.price {
    color: #ff4d4d;
    font-weight: bold;
    font-size: 16px;
}

/* DESCRIPTION */
.description {
    font-size: 13px;
    color: #666;
    margin-top: 10px;
    display: none;
}

/* SHOW DESCRIPTION ON CLICK */
.card.active .description {
    display: block;
}

/* BUTTON */
input[type="submit"] {
    width: 100%;
    margin-top: 10px;
    padding: 10px;
    background: #ff4d4d;
    color: white;
    border: none;
    border-radius: 10px;
    cursor: pointer;
    font-weight: 600;
    transition: 0.3s;
}

input[type="submit"]:hover {
    background: #e63e3e;
}

</style>

</head>

<body>

<header>🍽️ Food Menu</header>

<div class="container">

<%
List<Menu> allMenuByRestaurant = (List<Menu>) request.getAttribute("allMenuByRestaurant");

String currentCategory = "";

for(Menu menu : allMenuByRestaurant){

    if(menu.getCategory()!=null && !menu.getCategory().equals(currentCategory)){
        currentCategory = menu.getCategory();
%>

<div class="category-title"><%= currentCategory %></div>

<% } %>

<div class="card" onclick="toggleCard(this)">

    <img src="<%=request.getContextPath()%>/images/<%= 
        (menu.getImagePath()!=null && !menu.getImagePath().isEmpty()) 
        ? menu.getImagePath() 
        : "default.jpg" %>">

    <div class="card-content">

        <div class="title"><%=menu.getItemName() %></div>

        <div class="price">₹<%=menu.getPrice() %></div>

        <div class="description">
            <%=menu.getDescription() %>
        </div>

        <form action="cart" method="post">

            <input type="hidden" name="menuId" value="<%=menu.getMenuId()%>">
            <input type="hidden" name="itemName" value="<%=menu.getItemName()%>">
            <input type="hidden" name="price" value="<%=menu.getPrice()%>">
            <input type="hidden" name="quantity" value="1">
            <input type="hidden" name="action" value="add">

            <input type="submit" value="Add to Cart">

        </form>

    </div>
</div>

<%
}
%>

</div>

<script>
function toggleCard(card) {
    card.classList.toggle("active");
}
</script>

</body>
</html>