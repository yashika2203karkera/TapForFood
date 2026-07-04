<%@page import="java.util.List"%>
<%@page import="com.Tapforfood.model.Order"%>

<%
List<Order> orders = (List<Order>) request.getAttribute("orders");
%>

<!DOCTYPE html>
<html>
<head>
<%@ page contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<meta charset="UTF-8">
<meta charset="UTF-8">
<title>My Orders</title>

<link rel="stylesheet" href="css/myOrders.css">

</head>

<body>

<div class="container">

    <div class="page-header">

        <h1>My Orders</h1>

    </div>

    <% if(orders==null || orders.isEmpty()){ %>

        <div class="empty-card">

            <h2>No Orders Yet</h2>

            <p>Looks like you haven't placed any orders.</p>

            <a href="RestaurantServlet" class="browse-btn">
                Browse Restaurants
            </a>

        </div>

    <% } else { %>

        <% for(Order order : orders){ %>

        <div class="order-card">

            <div class="top">

                <div>

                    <h2>Order #<%=order.getOrderId()%></h2>

                    <p>Restaurant ID :
                        <%=order.getRestaurantId()%>
                    </p>

                </div>

                <span class="status
                <%=order.getOrderStatus().toLowerCase()%>">

                    <%=order.getOrderStatus()%>

                </span>

            </div>

            <div class="details">

                <div>

                    <label>Total Amount</label>

                    <h3>&#x20B9; <%=order.getTotalAmount()%></h3>

                </div>

                <div>

                    <label>Payment</label>

                    <h3><%=order.getPaymentMethod()%></h3>

                </div>

                <div>

                    <label>Delivery Address</label>

                    <h3><%=order.getDeliveryAddress()%></h3>

                </div>

            </div>

            <div class="bottom">

                <a href="OrderDetailsServlet?orderId=<%=order.getOrderId()%>"
                   class="details-btn">

                    View Details →

                </a>

            </div>

        </div>

        <% } %>

    <% } %>

</div>

</body>
</html>