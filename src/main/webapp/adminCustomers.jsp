<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.Tapforfood.model.User"%>

<%
List<User> users = (List<User>) request.getAttribute("users");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Manage Customers</title>

<link rel="stylesheet"
href="<%=request.getContextPath()%>/css/adminCustomers.css">

</head>

<body>

<div class="container">

<h1>Manage Customers</h1>

<form action="AdminCustomerServlet" method="get" class="search-box">

    <input type="text"
           name="keyword"
           placeholder="Search by name or email">

    <button type="submit">Search</button>

</form>

<table>

<thead>

<tr>
<th>ID</th>
<th>Name</th>
<th>Email</th>
<th>Phone</th>
<th>Role</th>
</tr>

</thead>

<tbody>

<%
if(users != null){

for(User user : users){
%>

<tr>

<td><%=user.getUserId()%></td>

<td><%=user.getFullName()%></td>

<td><%=user.getEmail()%></td>

<td><%=user.getPhoneNumber()%></td>

<td><%=user.getRole()%></td>

</tr>

<%
}
}
%>

</tbody>

</table>

<br>

<a href="AdminDashboardServlet" class="back-btn">
← Back to Dashboard
</a>

</div>

</body>
</html>