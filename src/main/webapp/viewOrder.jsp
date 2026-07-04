<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.Tapforfood.model.Order"%>
<%@ page import="com.Tapforfood.model.OrderItem"%>

<%
Order order = (Order)request.getAttribute("order");
List<OrderItem> orderItems =
(List<OrderItem>)request.getAttribute("orderItems");
%>



<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Order Details</title>

<link rel="stylesheet"
href="<%=request.getContextPath()%>/css/viewOrder.css">

</head>

<body>

<div class="container">

<h1>Order Details</h1>

<div class="order-info">

<p><b>Order ID :</b> #<%=order.getOrderId()%></p>

<p><b>User ID :</b> <%=order.getUserId()%></p>

<p><b>Restaurant ID :</b> <%=order.getRestaurantId()%></p>

<p><b>Delivery Address :</b> <%=order.getDeliveryAddress()%></p>

<p><b>Payment Method :</b> <%=order.getPaymentMethod()%></p>

<p><b>Payment Status :</b> <%=order.getPaymentStatus()%></p>

<p><b>Order Status :</b> <%=order.getOrderStatus()%></p>

<p><b>Total Amount :</b> ₹ <%=order.getTotalAmount()%></p>

</div>

<h2>Ordered Items</h2>


<table>

<tr>

<th>Item Name</th>

<th>Quantity</th>

<th>Price</th>

</tr>

<%
if(orderItems!=null){

for(OrderItem item:orderItems){
%>



<tr>

<td><%=item.getItemName()%></td>

<td><%=item.getQuantity()%></td>

<td>₹ <%=item.getPriceAtPurchase()%></td>

</tr>

<%
}
}
%>

</table>

<br>

<a href="AdminOrderServlet" class="back-btn">

← Back to Orders

</a>

</div>

</body>

</html>