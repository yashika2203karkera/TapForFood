<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%
int userId = Integer.parseInt(request.getAttribute("userId").toString());
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Checkout</title>

<link rel="stylesheet" href="css/checkout.css">

</head>
<body>

<div class="checkout-container">

    <h1>Checkout</h1>

    <form action="OrderServlet" method="post">

        <input type="hidden"
               name="userId"
               value="<%=userId%>">

        <!-- Replace dynamically later -->
        <input type="hidden"
               name="restaurantId"
               value="1">

        <!-- Replace dynamically later -->
        <input type="hidden"
               name="totalAmount"
               value="0">

        <label>Delivery Address</label>

        <textarea
                name="deliveryAddress"
                rows="4"
                required></textarea>

        <br><br>

        <label>Payment Method</label>

        <select name="paymentMethod">

            <option value="Cash On Delivery">
                Cash On Delivery
            </option>

            <option value="UPI">
                UPI
            </option>

            <option value="Card">
                Debit / Credit Card
            </option>

        </select>

        <br><br>

        <button type="submit">
            Place Order
        </button>


    </form>

</div>

</body>
</html>