<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>TapForFood - Sign Up</title>

<link rel="stylesheet" href="css/signup.css">

</head>
<body>

<div class="container">

    <h1>Create Account</h1>

    <form action="signup" method="post">

        <input type="text"
               name="fullName"
               placeholder="Full Name"
               required>

        <input type="email"
               name="email"
               placeholder="Email"
               required>

        <input type="text"
               name="phoneNumber"
               placeholder="Phone Number"
               required>

        <textarea
                name="address"
                placeholder="Delivery Address"
                rows="4"
                required></textarea>

        <input type="password"
               name="password"
               placeholder="Password"
               required>

        <button type="submit">
            Register
        </button>

    </form>

    <p>
        Already have an account?
        <a href="login.jsp">Login</a>
    </p>

</div>
  <footer>


© 2026 TapForFood | Java Web Project


</footer>

</body>
</html>