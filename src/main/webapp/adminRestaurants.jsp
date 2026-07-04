<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.Tapforfood.model.Restaurant"%>

<%
List<Restaurant> restaurants = (List<Restaurant>) request.getAttribute("restaurants");
%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">
<title>Restaurant Management</title>

<link rel="stylesheet"
href="<%=request.getContextPath()%>/css/adminRestaurants.css?v=2">
</head>

<body>

	<div class="container">

		<div class="page-header">

			<h1>Restaurant Management</h1>

			<a href="addRestaurant.jsp" class="add-btn"> + Add Restaurant </a>

		</div>

		<table>

			<thead>

				<tr>

					<th>ID</th>
					<th>Image</th>
					<th>Name</th>
					<th>Cuisine</th>
					<th>Rating</th>
					<th>Address</th>
					<th>Phone</th>
					<th>Actions</th>

				</tr>

			</thead>

			<tbody>

				<%
				if (restaurants != null && !restaurants.isEmpty()) {

					for (Restaurant restaurant : restaurants) {
				%>

				<tr>

					<td><%=restaurant.getRestaurantId()%></td>

					<td><img
						src="<%=request.getContextPath()%>/images/<%=restaurant.getImageUrl()%>"
						width="80" height="60"
						style="border-radius: 8px; object-fit: cover;" alt="Restaurant">

					</td>

					<td><%=restaurant.getName()%></td>

					<td><%=restaurant.getCuisineType()%></td>

					<td>⭐ <%=restaurant.getRating()%>
					</td>

					<td><%=restaurant.getAddress()%></td>

					<td><%=restaurant.getPhoneNumber()%></td>

					<td><a
						href="EditRestaurantServlet?id=<%=restaurant.getRestaurantId()%>"
						class="edit-btn"> Edit </a> <a
						href="DeleteRestaurantServlet?id=<%=restaurant.getRestaurantId()%>"
						class="delete-btn"
						onclick="return confirm('Delete this restaurant?')"> Delete </a></td>

				</tr>

				<%
				}

				} else {
				%>

				<tr>

					<td colspan="8" style="text-align: center; padding: 30px;">No
						Restaurants Found</td>

				</tr>

				<%
				}
				%>

			</tbody>

		</table>

		<br> <a href="AdminDashboardServlet" class="back-btn"> ← Back
			to Dashboard </a>

	</div>

</body>
</html>