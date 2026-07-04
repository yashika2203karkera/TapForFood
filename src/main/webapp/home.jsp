<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.Tapforfood.model.Restaurant"%>

<%
List<Restaurant> restaurantList =
(List<Restaurant>)request.getAttribute("restaurantList");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>TapForFood</title>

<link rel="stylesheet" href="css/home.css">

</head>
<body>

<header>

    <h1>TapForFood</h1>

    <a href="logout">Logout</a>

</header>

<div class="welcome">
    <h2>
        Welcome,
        <%= session.getAttribute("username") %> 
    </h2>
</div>

<div class="restaurant-container">

<%
if(restaurantList != null){

    for(Restaurant restaurant : restaurantList){
%>

<div class="restaurant-card">

<img src="images/<%=restaurant.getImageUrl()%>"
     alt="<%=restaurant.getName()%>">

    <div class="restaurant-details">

        <h2><%=restaurant.getName()%></h2>

        <p><b>Cuisine :</b>
   <%=restaurant.getCuisineType()%></p>

<p>
    <b>Rating :</b>
    ⭐ <%= String.format("%.1f", restaurant.getAverageRating()) %>
    (<%= restaurant.getReviewCount() %> Reviews)
</p>

<p><b>Address :</b>
   <%=restaurant.getAddress()%></p>

<p><b>📞 Phone :</b>
   <%=restaurant.getPhoneNumber()%></p>

<a href="RestaurantMenuServlet?restaurantId=<%=restaurant.getRestaurantId()%>">
    <button>View Menu</button>
</a>
    </div>

</div>

<%
    }
}
%>

</div>
  <footer>

<p>
© 2026 TapForFood | Java Web Project
</p>

</footer>

</body>
</html>