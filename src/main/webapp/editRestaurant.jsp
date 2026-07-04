<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="com.Tapforfood.model.Restaurant"%>

<%
Restaurant restaurant =
(Restaurant)request.getAttribute("restaurant");
%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Edit Restaurant</title>

<link rel="stylesheet"
href="<%=request.getContextPath()%>/css/adminRestaurantForm.css">

</head>

<body>

<div class="container">

<h1>Edit Restaurant</h1>

<form action="UpdateRestaurantServlet" method="post">

<input type="hidden"
name="restaurantId"
value="<%=restaurant.getRestaurantId()%>">

<label>Name</label>
<input type="text"
name="name"
value="<%=restaurant.getName()%>">

<label>Cuisine</label>
<input type="text"
name="cuisineType"
value="<%=restaurant.getCuisineType()%>">

<label>Address</label>
<textarea name="address"><%=restaurant.getAddress()%></textarea>

<label>Phone</label>
<input type="text"
name="phoneNumber"
value="<%=restaurant.getPhoneNumber()%>">

<label>Rating</label>
<input type="number"
step="0.1"
name="rating"
value="<%=restaurant.getRating()%>">

<label>Image URL</label>
<input type="text"
name="imageUrl"
value="<%=restaurant.getImageUrl()%>">

<button type="submit">

Update Restaurant

</button>

</form>

<br>

<a href="AdminRestaurantServlet">

← Back

</a>

</div>

</body>
</html>