<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Restaurant</title>

<link rel="stylesheet"
href="<%=request.getContextPath()%>/css/adminRestaurantForm.css">

</head>
<body>

<div class="container">

<h1>Add Restaurant</h1>

<form action="AddRestaurantServlet" method="post">

<label>Restaurant Name</label>
<input type="text"
name="name"
required>

<label>Cuisine</label>
<input type="text"
name="cuisineType"
required>

<label>Address</label>
<textarea
name="address"
required></textarea>

<label>Phone</label>
<input type="text"
name="phoneNumber"
required>

<label>Rating</label>
<input type="number"
step="0.1"
min="0"
max="5"
name="rating"
required>

<label>Image URL</label>
<input type="text"
name="imageUrl"
placeholder="images/restaurant.jpg"
required>

<button type="submit">
Save Restaurant
</button>

</form>

<a href="AdminRestaurantServlet">
← Back
</a>

</div>

</body>
</html>