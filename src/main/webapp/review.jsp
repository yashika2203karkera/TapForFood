<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Write Review</title>
<link rel="stylesheet" href="css/review.css">
</head>
<body>

<div class="container">

<h2>Write Your Review</h2>
<h3>Menu Item ID = <%= request.getParameter("menuItemId") %></h3>
<%
String menuItemId = request.getParameter("menuItemId");
%>

<form action="SubmitReviewServlet" method="post">

    <input type="hidden" name="menuItemId" value="<%= menuItemId %>">

    <label>Rating:</label>
    <select name="rating" required>
        <option value="1">1 ⭐</option>
        <option value="2">2 ⭐⭐</option>
        <option value="3">3 ⭐⭐⭐</option>
        <option value="4">4 ⭐⭐⭐⭐</option>
        <option value="5">5 ⭐⭐⭐⭐⭐</option>
    </select>

    <br><br>

    <label>Comment:</label><br>
    <textarea name="comment" rows="5" cols="40" required></textarea>

    <br><br>

    <button type="submit">Submit Review</button>

</form>

</div>

</body>
</html>