# 🔐 Smart Auth -- JWT Authentication System

## 📌 Overview

Smart Auth is a secure backend authentication system built using Spring
Boot.
It provides user registration, login, and JWT-based authentication for
securing REST APIs.

This project demonstrates real-world backend security implementation.

------------------------------------------------------------------------

## 🚀 Features

-   User Registration
-   User Login
-   JWT Token Generation
-   Secure API Endpoints
-   Password Encryption (BCrypt)
-   Global Exception Handling
-   Clean Layered Architecture

------------------------------------------------------------------------

## 🛠 Tech Stack

-   Java 17
-   Spring Boot
-   Spring Security
-   JWT (JSON Web Token)
-   MySQL
-   Maven

------------------------------------------------------------------------

## 🏗 Project Architecture

Controller → Service → Repository → Model → Security Config

------------------------------------------------------------------------

## 🔑 API Endpoints

### 🔹 Authentication APIs

  Method   Endpoint             Description
  -------- -------------------- -----------------------
  POST     /api/auth/register   Register new user
  POST     /api/auth/login      Login & get JWT token

### 🔹 Secured APIs

  Method   Endpoint            Description
  -------- ------------------- ---------------------------------
  GET      /api/user/profile   Get user details (JWT required)

------------------------------------------------------------------------

## ⚙️ How To Run

1.  Clone the repository
2.  Configure MySQL credentials in `application.properties`
3.  Run the Spring Boot application
4.  Use Postman to test APIs
5.  Use the JWT token in Authorization header:

Authorization: Bearer `<your_token>`{=html}

------------------------------------------------------------------------

## 💡 What This Project Demonstrates

-   Backend Authentication Flow
-   JWT Security Implementation
-   Secure Password Handling
-   Exception Handling Best Practices
-   Clean Code Structure

------------------------------------------------------------------------

## 👨‍💻 Author

Mathavan
Backend Developer specializing in Java & Spring Boot.
