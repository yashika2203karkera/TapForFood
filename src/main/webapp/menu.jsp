<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.Tapforfood.model.Menu"%>

<%
List<Menu> menuList = (List<Menu>) request.getAttribute("menuList");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Restaurant Menu</title>

<link rel="stylesheet" href="css/menu.css">

</head>
<body>

<header>

    <h1>🍔 TapForFood</h1>

    <a href="RestaurantServlet">Back</a>

</header>

<div class="menu-title">
    <h1>Restaurant Menu</h1>
</div>

<div class="menu-container">

<%
if(menuList != null){

    for(Menu menu : menuList){
%>

<div class="menu-card">

    <img src="<%=request.getContextPath()%>/<%=menu.getImageUrl()%>"
         alt="<%=menu.getName()%>"
         class="food-image">

    <div class="menu-details">

        <h2><%=menu.getName()%></h2>

        <p><%=menu.getDescription()%></p>

        <h3 class="price">
            ₹ <%=menu.getPrice()%>
        </h3>

        <p class="availability">
            Availability :
            <% if(menu.isAvailable()){ %>
                <span class="available">Available</span>
            <% } else { %>
                <span class="not-available">Not Available</span>
            <% } %>
        </p>

        <% if(menu.isAvailable()){ %>

        <form action="AddToCartServlet"
              method="post"
              class="cart-form">

            <input type="hidden"
                   name="menuItemId"
                   value="<%=menu.getMenuItemId()%>">

            <input type="hidden"
                   name="userId"
                   value="1">

            <input type="number"
                   name="quantity"
                   value="1"
                   min="1">

            <button type="submit">
                Add To Cart
            </button>

        </form>

        <% } else { %>

        <div class="cart-form">

            <button type="button"
                    disabled
                    style="background:#999;
                           color:white;
                           cursor:not-allowed;
                           width:100%;">
                Out of Stock
            </button>

        </div>

        <% } %>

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