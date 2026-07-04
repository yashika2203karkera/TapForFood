# 🍔 TapForFood – Online Food Delivery Web Application

## 📌 Project Overview

TapForFood is a Java Full Stack web application developed to provide an online food ordering platform. The application allows users to browse restaurants, explore menus, add items to cart, place orders, and manage their profiles.

It also includes a dedicated Admin Panel that helps administrators manage restaurants, menus, customers, orders, and reviews efficiently.

The project follows **MVC Architecture** with DAO Design Pattern for better code organization and database interaction.

---

## 🚀 Features

### 👤 User Module
- User Registration and Login
- Secure Authentication using Session Management
- Browse Restaurants
- View Restaurant Menus
- Add Items to Cart
- Update and Manage Cart
- Checkout with Delivery Details
- Place Orders
- View Order History
- Submit Reviews

### 🔐 Admin Module
- Secure Admin Login
- Admin Dashboard
- Manage Restaurants
  - Add Restaurant
  - Update Restaurant
  - Delete Restaurant
- Manage Menu Items
  - Add Menu Items
  - Edit Menu Items
  - Delete Menu Items
- View and Manage Customers
- Manage Orders
- Update Order Status
- Manage Customer Reviews

---

## 🛠️ Technologies Used

### Backend
- Java 17
- Java Servlets
- JSP (Java Server Pages)
- JDBC

### Frontend
- HTML
- CSS
- JavaScript

### Database
- MySQL 8.0

### Tools & Server
- Eclipse IDE
- Apache Maven
- Apache Tomcat 10.1
- MySQL Workbench

---

## 🏗️ Project Structure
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

---

## 🏛️ Architecture

The application follows **MVC Architecture**:

- **Model**: Represents application data using Java POJO classes.
- **View**: JSP pages provide the user interface.
- **Controller**: Servlets handle requests and responses.
- **DAO Layer**: Handles database operations using JDBC.

---

## ⚙️ How to Run the Project

### Prerequisites
- JDK 17 installed
- Eclipse IDE
- Apache Tomcat 10.1
- MySQL Server

### Steps

1. Clone the repository:
2. Import the project into Eclipse.
3. Configure Apache Tomcat Server.
4. Create the MySQL database and update database credentials in the project.
5. Run the project on Tomcat Server.
6. Open in browser:http://localhost:8080/TapForFood/

---

## 📊 Database Integration

The application uses MySQL database for storing:

- User details
- Restaurant information
- Menu items
- Cart details
- Orders
- Reviews

Database connectivity is implemented using JDBC.

---

## 🔮 Future Enhancements

- Online Payment Integration
- AI-based Food Recommendation System
- Email Notifications
- Mobile Application Version
- Cloud Deployment