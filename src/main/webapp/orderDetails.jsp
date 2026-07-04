<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.Tapforfood.model.OrderItem"%>

<%
List<OrderItem> orderItems =
(List<OrderItem>) request.getAttribute("items");
%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>Order Details</title>

<link rel="stylesheet"
href="css/orderDetails.css">

</head>

<body>

<div class="container">

<h1>Order Details</h1>

<table>

<tr>
    <th>Food Item</th>
    <th>Quantity</th>
    <th>Price</th>
    <th>Total</th>
    <th>Review</th>
</tr>

<%

double grandTotal = 0;

for(OrderItem item : orderItems){

double total =
item.getQuantity()*item.getPriceAtPurchase();

grandTotal += total;

%>

<tr>

    <td><%=item.getItemName()%></td>

    <td><%=item.getQuantity()%></td>

    <td>₹ <%=item.getPriceAtPurchase()%></td>

    <td>₹ <%=total%></td>

  <td>
    <a href="review.jsp?menuItemId=<%=item.getMenuItemId()%>" class="review-btn">
    ⭐ Write Review
</a>
</td>

</tr>

<%
}
%>

<tr>

<td colspan="3"><b>Grand Total</b></td>

<td><b>₹ <%=grandTotal%></b></td>

</tr>

</table>

<br>

<a href="MyOrdersServlet"
class="back-btn">

Back to My Orders

</a>

</div>

</body>

</html>