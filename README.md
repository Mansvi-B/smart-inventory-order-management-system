# 📦 Smart Inventory & Order Management System

A backend REST API developed using **Spring Boot** for efficient inventory and order management. The application provides secure authentication, role-based authorization, product management, category management, order processing, and inventory monitoring through RESTful APIs.

---

## ✨ Features

### 🔐 Authentication & Security
- User Registration
- User Login
- JWT Authentication
- BCrypt Password Encryption
- Role-Based Access Control (ADMIN / USER)

### 📦 Product Management
- Add Product
- Update Product
- Delete Product
- View Products
- Search Products
- Pagination
- Sorting

### 📂 Category Management
- Create Category
- Update Category
- Delete Category
- View Categories

### 🛒 Order Management
- Place Orders
- View Orders

### 📊 Dashboard APIs
- Total Products
- Total Categories
- Total Orders
- Low Stock Products

### 📖 API Documentation
- Swagger UI Integration

---

# 🏗 Project Architecture

The application follows a layered architecture:

```
Controller
     ↓
Service
     ↓
Repository
     ↓
MySQL Database
```

Project Packages:

```
src/main/java/com/mansvi/smartinventorymanagement
│
├── auth
├── config
├── controller
├── dto
├── entity
├── exception
├── repository
├── security
└── service
```

---

# 🛠 Tech Stack

- Java 21
- Spring Boot
- Spring Security
- JWT
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Swagger (OpenAPI)

---

# 🚀 Running the Project

## 1. Clone the repository

```bash
git clone https://github.com/Mansvi-B/smart-inventory-order-management-system.git
```

## 2. Configure the database

Update:

```
src/main/resources/application.properties
```

using the values shown in:

```
application-example.properties
```

## 3. Run the application

```bash
mvn spring-boot:run
```

---

# 📖 Swagger API Documentation

After running the application:

```
http://localhost:8080/swagger-ui/index.html
```

---

# 📌 Future Enhancements

- Docker Support
- Cloud Deployment
- Email Notifications
- Inventory Analytics Dashboard
- Unit & Integration Testing

---

# 👩‍💻 Author

**Mansvi Bhoyar**

- LinkedIn: https://www.linkedin.com/in/mansvi-bhoyar
- GitHub: https://github.com/Mansvi-B
