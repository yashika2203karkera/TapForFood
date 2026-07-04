<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="com.Tapforfood.model.Order"%>
<%
List<Order> recentOrders =
(List<Order>)request.getAttribute("recentOrders");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Dashboard</title>

<link rel="stylesheet"
href="<%=request.getContextPath()%>/css/adminDashboard.css">

<link rel="stylesheet"
href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">

</head>
<body>

<div class="navbar">

    <div class="logo">
        🍔 TapForFood Admin
    </div>

    <div class="nav-right">
        <span>Welcome, Admin</span>

        <a href="LogoutServlet" class="logout-btn">
            Logout
        </a>
    </div>

</div>


<div class="container">

    <div class="hero">

        <h1>Dashboard</h1>

        <p>
            Manage restaurants, menus, orders and customers efficiently.
        </p>

    </div>



    <div class="stats">

        <div class="stat-card">

            <i class="fa-solid fa-shop"></i>

            <h2>Restaurants</h2>

           <h1><%= request.getAttribute("restaurantCount") %></h1>

        </div>

        <div class="stat-card">

            <i class="fa-solid fa-utensils"></i>

            <h2>Menu Items</h2>

           <h1><%= request.getAttribute("menuCount") %></h1>

        </div>

        <div class="stat-card">

            <i class="fa-solid fa-cart-shopping"></i>

            <h2>Orders</h2>

          <h1><%= request.getAttribute("orderCount") %></h1>

        </div>

        <div class="stat-card">

            <i class="fa-solid fa-users"></i>

            <h2>Customers</h2>

      <h1><%= request.getAttribute("customerCount") %></h1>

        </div>

    </div>


    <h2 class="section-title">
        Quick Actions
    </h2>

    <div class="actions">

        <a href="AdminRestaurantServlet" class="action-card">

            <i class="fa-solid fa-shop"></i>

            <h3>Restaurants</h3>

        </a>

        <a href="AdminMenuServlet" class="action-card">

            <i class="fa-solid fa-utensils"></i>

            <h3>Menu</h3>

        </a>

        <a href="AdminOrderServlet" class="action-card">

            <i class="fa-solid fa-box"></i>

            <h3>Orders</h3>

        </a>

        <a href="AdminCustomerServlet" class="action-card">

            <i class="fa-solid fa-users"></i>

            <h3>Customers</h3>

        </a>
<a href="AdminReviewServlet" class="action-card">
    <div class="card-icon">⭐</div>
    <h3>Reviews</h3>
    <p>Manage customer reviews</p>
</a>

<div class="stat-card">

    <h2><%=request.getAttribute("reviewCount")%></h2>

    <p>Total Reviews</p>

</div>
    </div>

</div>
<div class="recent-orders">

    <h2>Recent Orders</h2>

    <table>

        <tr>
            <th>Order ID</th>
            <th>User ID</th>
            <th>Restaurant ID</th>
            <th>Total</th>
            <th>Status</th>
        </tr>

        <%
        if (recentOrders != null) {
            for (Order order : recentOrders) {
        %>

        <tr>
            <td>#<%=order.getOrderId()%></td>
            <td><%=order.getUserId()%></td>
            <td><%=order.getRestaurantId()%></td>
            <td>₹ <%=order.getTotalAmount()%></td>
            <td><%=order.getOrderStatus()%></td>
        </tr>

        <%
            }
        }
        %>

    </table>

</div>
</body>
</html>