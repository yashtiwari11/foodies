# 🍔 Foodies - Online Food Delivery Application

> **Foodies** is a full-stack food delivery platform designed to provide a seamless ordering experience for users and robust management tools for administrators.

---

## 🚀 Project Overview

Foodies is a comprehensive solution built with a modern tech stack, featuring a responsive user frontend, a powerful admin dashboard, and a secure, scalable backend API.

- **📱 User App**: Browse menus, manage cart, place orders, and track order history.
- **👨‍💻 Admin Panel**: Manage food items, monitor orders, and update order statuses.
- **🔒 Secure API**: Robust RESTful API handling authentication, data management, and payments.

---

## 🛠️ Tech Stack

### Frontend (User & Admin)
- **Framework**: React 19
- **Build Tool**: Vite
- **Styling**: Bootstrap 5, Custom CSS
- **State/Routing**: React Router DOM, React Toastify

### Backend (API)
- **Framework**: Spring Boot 3.3.5
- **Language**: Java 21
- **Database**: MongoDB
- **Security**: JWT Authentication, Spring Security

### Integrations & Tools
- **Payment Gateway**: Razorpay
- **Cloud Storage**: AWS S3 (for image storage)
- **API Testing**: Postman / Swagger

---

## ✨ Key Features

### 👤 User Application (`/foodies`)
- **Authentication**: Secure Login/Sign Up.
- **Explore Food**: Browse various food categories and items.
- **Cart Management**: Add/remove items, adjust quantities.
- **Order Placement**: Secure checkout with Razorpay integration.
- **Order History**: View past orders and status.

### 🛡️ Admin Panel (`/adminpanel`)
- **Product Management**: Add new food items with images (uploaded to AWS S3).
- **Menu Control**: List, edit, or remove food items.
- **Order Management**: View all customer orders and update their status (e.g., Food Processing, Out for delivery, Delivered).

---

## 📂 Directory Structure

```plaintext
root
├── 📁 foodies          # User Frontend Application
├── 📁 adminpanel       # Admin Dashboard Application
└── 📁 foodiesapi       # Spring Boot Backend API
```

---

## ⚡ Getting Started

### Prerequisites
- Include **Node.js** (v18+)
- Include **Java JDK** (v21)
- Include **Maven**
- Include **MongoDB** running locally or a connection string

### 1. Backend Setup (`foodiesapi`)
```bash
cd foodiesapi
# Configure application.properties with your MongoDB URI, AWS S3 keys, and Razorpay credentials
./mvnw spring-boot:run
```

### 2. User App Setup (`foodies`)
```bash
cd foodies
npm install
npm run dev
```

### 3. Admin Panel Setup (`adminpanel`)
```bash
cd adminpanel
npm install
npm run dev
```

---

## 🤝 Contributing
Contributions are welcome! Please fork the repository and create a pull request.

## 📄 License
This project is licensed under the MIT License.
