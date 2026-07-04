<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Order Successful</title>

<link rel="stylesheet" href="css/success.css">

</head>
<body>

<div class="success-container">

  <h1>🎉 Order Placed Successfully!</h1>

<p>
    Thank you for ordering with <b>TapForFood</b>.
</p>

<p>
    <strong>Order ID :</strong>
    #<%= session.getAttribute("orderId") %>
</p>

<p>
    <strong>Estimated Delivery :</strong>
    <%= session.getAttribute("deliveryTime") %>
</p>

<p>
    Your order has been placed successfully and will be delivered soon.
</p>

<a href="RestaurantServlet" class="continue-btn">
    Continue Shopping
</a>

<br><br>

<br>

<a href="MyOrdersServlet">
    My Orders
</a>

<br><br>

<a href="LogoutServlet">
    Logout
</a>



</div>
  <footer>

<p>
© 2026 TapForFood | Java Web Project
</p>

</footer>
</body>
</html>