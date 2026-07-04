<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.Tapforfood.model.Menu"%>

<%
List<Menu> menuList = (List<Menu>)request.getAttribute("menuList");
%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Menu Management</title>

<link rel="stylesheet"
href="<%=request.getContextPath()%>/css/adminMenu.css?v=2">

</head>

<body>

<div class="container">

<div class="page-header">
    <h1>Menu Management</h1>

    <div>
        <a href="addMenu.jsp" class="add-btn">
            + Add Menu Item
        </a>
    </div>
</div>

    <table>

        <thead>

        <tr>

            <th>ID</th>
            <th>Image</th>
            <th>Restaurant ID</th>
            <th>Food Name</th>
            <th>Description</th>
            <th>Price</th>
            <th>Available</th>
            <th>Actions</th>

        </tr>

        </thead>

        <tbody>

<%
if(menuList != null){

for(Menu menu : menuList){
%>

<tr>

<td><%=menu.getMenuItemId()%></td>

<td>

<img src="<%=request.getContextPath()%>/<%=menu.getImageUrl()%>"
width="80"
height="60"
style="border-radius:8px;object-fit:cover;">

</td>

<td><%=menu.getRestaurantId()%></td>

<td><%=menu.getName()%></td>

<td><%=menu.getDescription()%></td>

<td>₹ <%=menu.getPrice()%></td>

<td>

<% if(menu.isAvailable()){ %>

<span style="color:green;font-weight:bold;">
Available
</span>

<% }else{ %>

<span style="color:red;font-weight:bold;">
Not Available
</span>

<% } %>

</td>

<td>
    <div style="display:flex;flex-direction:column;gap:8px;align-items:center;">
        <a href="EditMenuServlet?id=<%=menu.getMenuItemId()%>"
           style="background:#28a745;color:white;padding:8px 15px;border-radius:6px;text-decoration:none;">
            Edit
        </a>

        <a href="DeleteMenuServlet?id=<%=menu.getMenuItemId()%>"
           style="background:#dc3545;color:white;padding:8px 15px;border-radius:6px;text-decoration:none;"
           onclick="return confirm('Delete this menu item?')">
            Delete
        </a>
    </div>
</td>

</tr>

<%
}
}
%>

        </tbody>

    </table>

    <br>

    <a href="AdminDashboardServlet"
       class="back-btn">

       ← Back to Dashboard

    </a>

</div>

</body>
</html>