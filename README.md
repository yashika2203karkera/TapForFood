# 🍔 TapForFood

TapForFood is a Java Web-based Online Food Ordering System that allows users to browse restaurants, view menus, add items to the cart, and place orders. It is developed using JSP, Servlets, JDBC, and MySQL following the MVC architecture.

## ✨ Features

- User Registration & Login
- Restaurant Listing
- Menu Display
- Add to Cart
- Update & Remove Cart Items
- Checkout & Order Placement
- Order ID Generation
- Session Management

## 🛠 Tech Stack

- Java
- JSP & Servlets
- JDBC
- MySQL
- HTML & CSS
- Apache Tomcat

## 📁 Project Structure

```
TapForFood/
├── src/
│   ├── controller/
│   ├── dao/
│   ├── daoimpl/
│   ├── model/
│   └── util/
├── webapp/
│   ├── css/
│   ├── images/
│   ├── login.jsp
│   ├── signup.jsp
│   ├── home.jsp
│   ├── menu.jsp
│   ├── cart.jsp
│   ├── checkout.jsp
│   └── success.jsp
└── README.md
```

## 🗄 Database Tables

- users
- restaurants
- menu
- cart
- cart_items
- orders
- order_items

## ▶️ Run the Project

1. Clone the repository.
2. Import into Eclipse.
3. Configure MySQL in `DBConnection.java`.
4. Run on Apache Tomcat.
5. Open `http://localhost:8080/TapForFood`.
