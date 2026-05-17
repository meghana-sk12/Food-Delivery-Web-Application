<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.restaurant.Model.Restaurant" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Food App</title>

<style>

body {
    margin: 0;
    font-family: Arial, sans-serif;
    background-color: #f5f5f5;
}

/* Navbar */
.navbar {
    background-color: #ff5200;
    color: white;
    padding: 15px 40px;
    font-size: 22px;
    font-weight: bold;
}

/* Grid Layout */
.container {
    padding: 30px;
    display: grid;
    grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
    gap: 20px;
}

/* Card */
.card {
    background-color: white;
    border-radius: 12px;
    overflow: hidden;
    box-shadow: 0 2px 10px rgba(0,0,0,0.1);
    transition: 0.3s;
    cursor: pointer;
}

.card:hover {
    transform: scale(1.05);
}

/* Image */
.card img {
    width: 100%;
    height: 160px;
    object-fit: cover;
}

/* Content */
.card-content {
    padding: 12px;
}

.name {
    font-size: 18px;
    font-weight: bold;
    margin-bottom: 5px;
}

.cuisine {
    font-size: 14px;
    color: gray;
}

.rating {
    margin-top: 8px;
    font-size: 14px;
    color: green;
    font-weight: bold;
}

</style>

</head>

<body>

<div class="navbar">🍔 Food Delivery App</div>

<div class="container">

<%
List<Restaurant> allRestaurants = (List<Restaurant>)request.getAttribute("allRestaurants");

if(allRestaurants != null && !allRestaurants.isEmpty()){
    for(Restaurant restaurant : allRestaurants){
%>
<a href="menu?restaurant_id=<%=restaurant.getRestaurantId() %>">
<div class="card">

    <img src="<%=request.getContextPath()%>/images/<%=restaurant.getImagePath()%>">

    <div class="card-content">
        <div class="name"><%=restaurant.getName()%></div>
        <div class="cuisine"><%=restaurant.getCuisineType()%></div>
        <div class="rating">⭐ <%=restaurant.getRating()%></div>
    </div>

</div>
</a>
<%
    }
} else {
%>

<h2>No Restaurants Available</h2>

<%
}
%>

</div>

</body>
</html>
