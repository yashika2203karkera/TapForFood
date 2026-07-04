<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.Tapforfood.model.Order"%>

<%
List<Order> orders = (List<Order>)request.getAttribute("orders");
%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Order Management</title>

<link rel="stylesheet"
href="<%=request.getContextPath()%>/css/adminOrders.css">

</head>

<body>

<div class="container">

<h1>Order Management</h1>

<table>

<tr>

<th>Order ID</th>
<th>User</th>
<th>Restaurant</th>
<th>Total</th>
<th>Payment</th>
<th>Status</th>
<th>Actions</th>

</tr>

<%
if(orders!=null){

for(Order order:orders){
%>

<tr>

<td>#<%=order.getOrderId()%></td>

<td><%=order.getUserId()%></td>

<td><%=order.getRestaurantId()%></td>

<td>₹ <%=order.getTotalAmount()%></td>

<td><%=order.getPaymentMethod()%></td>

<td><%=order.getOrderStatus()%></td>

<td>

<a href="ViewOrderServlet?id=<%=order.getOrderId()%>">
View
</a>

|

<a href="UpdateOrderStatusServlet?id=<%=order.getOrderId()%>">
Update
</a>

</td>

</tr>

<%
}
}
%>

</table>

<br>

<a href="AdminDashboardServlet">

Back to Dashboard

</a>

</div>

</body>
</html>