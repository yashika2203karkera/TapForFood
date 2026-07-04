<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Add Menu Item</title>

<link rel="stylesheet"
href="<%=request.getContextPath()%>/css/adminRestaurantForm.css">

</head>

<body>

<div class="container">

<h1>Add Menu Item</h1>

<form action="AddMenuServlet" method="post">

<label>Restaurant ID</label>
<input type="number"
name="restaurantId"
required>

<label>Food Name</label>
<input type="text"
name="name"
required>

<label>Description</label>
<textarea
name="description"
required></textarea>

<label>Price</label>
<input type="number"
step="0.01"
name="price"
required>

<label>Image URL</label>
<input type="text"
name="imageUrl"
placeholder="images/pizza.jpg"
required>

<label>Available</label>

<select name="available">

<option value="true">
Available
</option>

<option value="false">
Not Available
</option>

</select>

<button type="submit">

Add Menu Item

</button>

</form>

<br>

<a href="AdminMenuServlet">

← Back to Menu

</a>

</div>

</body>
</html>