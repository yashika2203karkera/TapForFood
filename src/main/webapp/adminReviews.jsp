<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.Tapforfood.model.Review"%>

<%
List<Review> reviews =
(List<Review>)request.getAttribute("reviews");
%>
<p>Total Reviews = <%= reviews == null ? "NULL" : reviews.size() %></p>
<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Manage Reviews</title>

<link rel="stylesheet"
href="<%=request.getContextPath()%>/css/adminReviews.css">

</head>

<body>

<div class="container">

<h1>Manage Reviews</h1>

<table>

<thead>

<tr>

<th>Review ID</th>
<th>User ID</th>
<th>Menu Item ID</th>
<th>Rating</th>
<th>Comment</th>
<th>Action</th>

</tr>

</thead>

<tbody>

<%
if(reviews!=null){

for(Review review:reviews){
%>

<tr>

<td><%=review.getReviewId()%></td>

<td><%=review.getUserId()%></td>

<td><%=review.getMenuItemId()%></td>

<td><%=review.getRating()%>/5</td>

<td><%=review.getComment()%></td>

<td>

<a href="DeleteReviewServlet?id=<%=review.getReviewId()%>"
class="delete-btn"
onclick="return confirm('Delete this review?');">

Delete

</a>

</td>

</tr>

<%
}
}
%>

</tbody>

</table>

<br>

<a href="AdminDashboardServlet" class="back-btn">

← Back to Dashboard

</a>

</div>

</body>
</html>