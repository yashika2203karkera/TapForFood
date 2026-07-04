<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>TapForFood - Login</title>

<link rel="stylesheet" href="css/login.css">

</head>

<body>

<div class="container">

    <h1>TapForFood</h1>

    <form action="login" method="post">

        <input type="email"
               name="email"
               placeholder="Enter Email"
               required>

        <input type="password"
               name="password"
               placeholder="Enter Password"
               required>

        <button type="submit">
            Login
        </button>

    </form>

    <p>
        New User?
        <a href="signup.jsp">Register Here</a>
    </p>

</div>
  <footer>


© 2026 TapForFood | Java Web Project


</footer>

</body>
</html>