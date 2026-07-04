<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="com.Tapforfood.model.Menu"%>

<%
Menu menu = (Menu) request.getAttribute("menu");
%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">
<title>Edit Menu Item</title>

<link rel="stylesheet"
href="<%=request.getContextPath()%>/css/adminMenu.css">

<style>

body{
    font-family:Arial,sans-serif;
    background:#f5f7fb;
}

.container{
    width:600px;
    margin:40px auto;
    background:white;
    padding:30px;
    border-radius:12px;
    box-shadow:0 5px 20px rgba(0,0,0,.1);
}

h1{
    color:#ff6600;
    margin-bottom:25px;
}

input,
textarea,
select{

    width:100%;
    padding:12px;
    margin-bottom:18px;
    border:1px solid #ccc;
    border-radius:8px;

}

button{

    width:100%;
    padding:14px;
    border:none;
    border-radius:8px;
    background:#ff6600;
    color:white;
    font-size:18px;
    cursor:pointer;

}

button:hover{

    background:#e55b00;

}

</style>

</head>

<body>

<div class="container">

<h1>Edit Menu Item</h1>

<form action="UpdateMenuServlet" method="post">

<input type="hidden"
name="menuItemId"
value="<%=menu.getMenuItemId()%>">

<label>Restaurant ID</label>

<input
type="number"
name="restaurantId"
value="<%=menu.getRestaurantId()%>"
required>

<label>Food Name</label>

<input
type="text"
name="name"
value="<%=menu.getName()%>"
required>

<label>Description</label>

<textarea
name="description"><%=menu.getDescription()%></textarea>

<label>Price</label>

<input
type="number"
step="0.01"
name="price"
value="<%=menu.getPrice()%>"
required>

<label>Image URL</label>

<input
type="text"
name="imageUrl"
value="<%=menu.getImageUrl()%>"
required>

<label>Available</label>

<select name="available">

<option value="true"
<%=menu.isAvailable()?"selected":""%>>
Available
</option>

<option value="false"
<%=!menu.isAvailable()?"selected":""%>>
Not Available
</option>

</select>

<button type="submit">
Update Menu
</button>

</form>

</div>

</body>
</html>