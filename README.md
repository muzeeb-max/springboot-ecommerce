# 🛒 E-Commerce Website (Spring Boot + Thymeleaf + MySQL)

## Project Overview

Built a simple full-stack E-Commerce web application using **Spring Boot**, **Thymeleaf**, **MySQL**, **Spring Data JPA**, **HTML**, **CSS**, and **JavaScript**. The project was developed in multiple stages to understand how a real-world web application evolves from a static website to a database-driven application.

---

# 🚀 Development Stages

## ✅ Stage 1 – Static Frontend

- Designed the complete user interface using **HTML** and **CSS**.
- Hardcoded six products directly in the HTML.
- Implemented a responsive product card layout with images, product names, prices, ratings, and an **Add to Cart** button.

**Technologies Used**

- HTML
- CSS
- JavaScript

---

## ✅ Stage 2 – Dynamic Product Rendering

- Created a **Spring Boot** backend.
- Stored all product details in **MySQL** instead of hardcoding them.
- Built a **Product** entity and repository using **Spring Data JPA**.
- Retrieved products from the database and passed them to the frontend using the **Model** object.
- Used **Thymeleaf** to dynamically render all products in `index.html`.

**Concepts Learned**

- Spring MVC
- Model
- Thymeleaf
- Spring Data JPA
- MySQL

---

## ✅ Stage 3 – Shopping Cart

- Implemented a separate **Cart** module.
- Added products to the cart using the product ID.
- Displayed all cart items dynamically using Thymeleaf.
- Implemented quantity increase and decrease using JavaScript.
- Automatically removed a product when its quantity became zero.

**Concepts Learned**

- Fetch API
- DOM Manipulation
- REST API integration
- Controller-Service architecture

---

## ✅ Stage 4 – CRUD Operations

Implemented complete CRUD functionality for products and cart.

### Product APIs

- Add Product
- Get Product(s)is this g
- Update Product
- Delete Product

### Cart APIs

- Add to Cart
- Get Cart Items
- Remove Cart Item

**HTTP Methods Used**

- GET
- POST
- PUT
- DELETE

---

# 📂 Project Structure

```
src
├── Controller
│   ├── HomeController
│   ├── ProductController
│   └── CartController
│
├── Model
│   ├── Product
│   └── CartProduct
│
├── Service
│   ├── ProductService
│   └── CartService
│
├── Repository
│   ├── ProductRepository
│   └── CartRepository
│
├── templates
│   ├── index.html
│   └── cart.html
│
└── static
    ├── css
    ├── js
    └── images
```

---

# 🛠️ Technologies Used

### Backend

- Java
- Spring Boot
- Spring MVC
- Spring Data JPA
- Hibernate
- MySQL

### Frontend

- HTML5
- CSS3
- JavaScript
- Thymeleaf

### Tools

- Maven
- VS Code
- MySQL Workbench
- Git & GitHub

---

# 🎯 Features

- Display products from MySQL
- Dynamic product rendering using Thymeleaf
- Add products to cart
- Remove products from cart
- Increase and decrease product quantity
- Automatic total price updates
- RESTful CRUD APIs
- MVC architecture
- Database-driven application

---

# 📚 What I Learned

- Spring Boot project structure
- MVC Architecture
- REST API development
- CRUD operations using Spring Data JPA
- Thymeleaf templating
- Fetch API integration with Spring Boot
- DOM manipulation using JavaScript
- MySQL database integration
- Controller → Service → Repository workflow
- Building a complete full-stack application from scratch
