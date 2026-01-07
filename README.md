# 🛒 Ecommerce Backend (Spring Boot)

A complete backend ecommerce application built using **Spring Boot**, **Spring Security**, **JWT**, **JPA**, and **MySQL**.

This project focuses purely on backend architecture and APIs.  
Frontend and payment integration are intentionally out of scope.

---

## 🚀 Features

### ✅ Authentication & Security
- User Registration
- User Login
- Password Encryption (BCrypt)
- JWT-based Authentication
- Stateless Security

### ✅ Ecommerce Modules
- Product Management
- Cart Management
- Order & Checkout Flow
- Stock Validation

### ✅ Engineering Best Practices
- Layered Architecture (Controller / Service / Repository)
- Global Exception Handling
- Meaningful HTTP Status Codes
- Clean Package Structure

---

## 🧩 Tech Stack

- Java 17+
- Spring Boot
- Spring Security
- JWT
- Spring Data JPA
- MySQL
- Maven
- IntelliJ IDEA

---

## 📂 Project Structure

com.devansh.ecommerce
├── config
├── controller
├── service
├── repository
├── model
├── security
├── exception


---

## 🔐 Authentication APIs

### Register

POST /api/auth/register


```json
{
  "name": "Devansh",
  "email": "devansh@gmail.com",
  "password": "password123"
}
```
Response:
{
  "token": "JWT_TOKEN"
}
```

🔒 Protected APIs

Add header:

Authorization: Bearer <JWT_TOKEN>

🧪 API Testing

All APIs tested using Postman

Both positive and negative scenarios covered

📌 Notes

Frontend not included

Payment gateway not included

Designed for backend-focused roles

👨‍💻 Author

Devansh Kumar



