<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.Tapforfood.model.CartItem"%>
<%@ page import="com.Tapforfood.model.User"%>

<%
List<CartItem> cartItems =
(List<CartItem>) request.getAttribute("cartItems");

Double total = (Double) request.getAttribute("total");

if(total == null){
    total = 0.0;
}
User user = (User) session.getAttribute("loggedInUser");
int userId = user.getUserId();
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Cart</title>

<link rel="stylesheet" href="css/cart.css">

</head>
<body>

<header>

    <h1>🛒 My Cart</h1>

    <a href="RestaurantServlet">Continue Shopping</a>

</header>

<table>

    <tr>
        <th>Cart Item ID</th>
        <th>Food Item</th>
        <th>Price</th>
        <th>Quantity</th>
        <th>Subtotal</th>
        <th>Actions</th>
    </tr>

<%
if(cartItems != null){

for(CartItem item : cartItems){
%>

<tr>

    <td><%=item.getCartItemId()%></td>

    <td><%=item.getItemName()%></td>

    <td>₹ <%=item.getPrice()%></td>

    <!-- Quantity -->
    <td>

        <form action="UpdateCartServlet" method="post" class="update-form">

            <input type="hidden"
                   name="cartItemId"
                   value="<%=item.getCartItemId()%>">

            <input type="hidden"
       name="userId"
       value="<%= ((com.Tapforfood.model.User)session.getAttribute("loggedInUser")).getUserId() %>">

            <input type="number"
                   name="quantity"
                   value="<%=item.getQuantity()%>"
                   min="1"
                   class="qty-box">

            <button type="submit" class="update-btn">
                Update
            </button>

        </form>

    </td>

    <!-- Subtotal -->
    <td>

        ₹ <%=item.getPrice() * item.getQuantity()%>

    </td>

    <!-- Actions -->
    <td>

        <form action="RemoveCartServlet" method="post">

            <input type="hidden"
                   name="cartItemId"
                   value="<%=item.getCartItemId()%>">

            <input type="hidden"
       name="userId"
       value="<%= ((com.Tapforfood.model.User)session.getAttribute("loggedInUser")).getUserId() %>">

            <button type="submit" class="remove-btn">
                Remove
            </button>

        </form>

    </td>

</tr>

<%
}
}
%>

</table>

<div class="cart-summary">

    <h2 class="grand-total">
        Grand Total :
        <span>₹ <%=total%></span>
    </h2>

</div>

<form action="CheckoutServlet" method="get">

    <input type="hidden"
           name="userId"
           value="<%= ((com.Tapforfood.model.User)session.getAttribute("loggedInUser")).getUserId() %>">

    <button class="checkout-btn" type="submit">
        Proceed To Checkout
    </button>

</form>

<footer>

    <p>© 2026 TapForFood | Java Web Project</p>

</footer>

</body>
</html>