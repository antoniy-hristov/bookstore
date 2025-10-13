# 📚 Bookstore Backend API

A RESTful backend for a **Bookstore Management System** built with **Java Spring Boot**.  
Implements authentication, book & category management, and a shopping cart.  
Developed as part of a backend coding task.

---

## 🚀 Tech Stack

- **Java 17+**, **Spring Boot 3**, **Spring Security (JWT)**
- **Spring JDBC** (no Hibernate)
- **MySQL**, **Maven**
- **Postman** (for testing)

---

## 🧩 Features Overview

### 👤 User Management
- Register & Login (JWT Authentication)
- View / Edit Profile
- Change Password

### 📚 Book Management
- CRUD (Admin only)
- Pagination, Filtering, Search (by title, author, category)

### 🏷️ Category Management
- CRUD (Admin only)
- Users can filter books by category

### 🛒 Shopping Cart
- 1:1 cart per user
- Add / Remove / Update items
- View cart with total price

### 📦 Order Management (⏳ Pending)
- Place orders from cart
- View order history & status

### 🧪 Unit Tests (⏳ Pending)
- Planned for services, repositories, and controllers

---

## ⚙️ Setup

1. **Requirements:** Java 17+, Maven, MySQL
2. **DB config:** update `application.properties`
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/bookstore
   spring.datasource.username=root
   spring.datasource.password=yourpassword