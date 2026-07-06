# 🍔 Online Food Order System

## 📌 Project Overview

The Online Food Order System is a web-based application developed using Java, JSP, Servlets, JDBC, MySQL, HTML, CSS, and Apache Tomcat. The application allows users to browse restaurants, view food menus, add items to a shopping cart, and place food orders online.

This project is developed as a beginner-friendly Java Full Stack project to understand web application development using the MVC (Model-View-Controller) architecture.

---

## 🚀 Features

### 👤 User Module
- User Registration (Signup)
- User Login
- Session Management
- Logout

### 🍽 Restaurant Module
- Display all restaurants
- Restaurant details
- Restaurant images
- Cuisine information
- Restaurant ratings

### 📋 Menu Module
- View menu based on selected restaurant
- Display food images
- Food price
- Food description
- Food availability

### 🛒 Cart Module
- Add food items to cart
- Update quantity
- Delete items
- Calculate Grand Total
- Session-based cart management

### 💳 Checkout Module
- Delivery address
- Payment method selection
- Order confirmation

### 📦 Order Module
- Save order details
- Save ordered items
- Generate Order ID
- Order Success page

---

# 🛠 Technologies Used

## Frontend
- HTML5
- CSS3
- JSP

## Backend
- Java
- Servlets
- JDBC

## Database
- MySQL

## Server
- Apache Tomcat 10.1

## IDE
- Eclipse IDE

## Version Control
- Git
- GitHub

---

# 📂 Project Structure

```
OnlineFoodOrder
│
├── src/main/java
│
│   ├── com.foodorder.controller
│   ├── com.foodorder.dao
│   ├── com.foodorder.dao.impl
│   ├── com.foodorder.model
│   └── com.foodorder.DBUtil
│
├── src/main/webapp
│   ├── css
│   ├── images
│   ├── login.jsp
│   ├── signup.jsp
│   ├── home.jsp
│   ├── menu.jsp
│   ├── cart.jsp
│   ├── checkout.jsp
│   ├── orderSuccess.jsp
│   └── WEB-INF
│
└── Database
    └── food_order.sql
```

---

# 🗄 Database

Database Name

```
food_order
```

Main Tables

- users
- restaurant
- menu
- orders
- order_items

---

# ⚙️ Software Requirements

- Java JDK 17 or above
- Eclipse IDE
- Apache Tomcat 10.1
- MySQL Server
- MySQL Workbench
- Git

---

# ▶️ How to Run the Project

### Step 1

Clone the repository

```
git clone https://github.com/apekshaacharya2247-oss/OnlineFoodOrder.git
```

### Step 2

Import the project into Eclipse.

### Step 3

Create the database

```
food_order
```

### Step 4

Run the SQL script to create all tables.

### Step 5

Update the database credentials in

```
DBConnection.java
```

Example

```java
String url = "jdbc:mysql://localhost:3306/food_order";
String username = "root";
String password = "YOUR_PASSWORD";
```

### Step 6

Add Apache Tomcat 10.1 Server.

### Step 7

Run the project.

Open

```
http://localhost:8080/OnlineFoodOrder/
```

---

# 📷 Screenshots

You can add screenshots of:

- Login Page
- Signup Page
- Restaurant Page
- Menu Page
- Cart Page
- Checkout Page
- Order Success Page

---

# 📖 Learning Outcomes

This project helped in understanding:

- Java Web Development
- MVC Architecture
- JSP and Servlets
- JDBC Database Connectivity
- Session Management
- CRUD Operations
- Git & GitHub
- MySQL Integration

---

# 👩‍💻 Developed By

**Apeksha Acharya**

Java Full Stack Beginner Project

---

# 📄 License

This project is developed for educational and learning purposes.

---

# ⭐ If you like this project

Please consider giving this repository a ⭐ on GitHub.
