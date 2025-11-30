# Console-Based Admin–User Management System

![Java](https://img.shields.io/badge/Java-17+-red?style=for-the-badge&logo=java)  
![MySQL](https://img.shields.io/badge/MySQL-Database-blue?style=for-the-badge&logo=mysql)  
![Platform](https://img.shields.io/badge/Platform-Console-brightgreen?style=for-the-badge)  
![License](https://img.shields.io/badge/License-Free-lightgrey?style=for-the-badge)

A fully functional **console-based Admin & User Management System** developed in Java using JDBC and MySQL.  
Includes **secure login**, **OTP validation**, and **CRUD operations** for both Admin and User accounts.

---

## 📌 Table of Contents
- [Features](#-features)
- [Tech Stack](#-tech-stack)
- [Database Structure](#-database-structure)
- [Setup Instructions](#-setup-instructions)
- [Application Workflow](#-application-workflow)
- [Screenshots](#-screenshots)
- [Contact](#-contact)
- [License](#-license)

---

## 🚀 Features

### 🔐 Admin Features
- Create Admin Account  
- Admin Login (Email + Password + OTP)  
- Update any User  
- Delete any User  
- View All User Accounts  

---

### 👤 User Features
- Create User Account  
- User Login  
  - Mobile + Username + OTP  
  - OR Email + Password  
- Update Own Account  
- Delete Own Account  
- View Profile Details  

---

## 🛠️ Tech Stack

| Component      | Technology |
|----------------|------------|
| Programming Language | Java (JDK 17+) |
| Database | MySQL |
| Connector | JDBC (MySQL Connector) |
| UI | Console-based |
| Additional | Random OTP Generator |

---

## 📂 Database Structure

### Database: `account`  
### Table: `accountdetails`

| Column Name | Type      | Description          |
|-------------|-----------|----------------------|
| no          | BIGINT    | Mobile number        |
| username    | VARCHAR   | Username             |
| email       | VARCHAR   | Email address        |
| password    | VARCHAR   | Password             |
| otp         | INT       | 4-digit OTP          |

---

## 🔧 Setup Instructions

### 1️⃣ Create the Database
```sql
CREATE DATABASE account;
```

### 2️⃣ Create Required Table
```sql
CREATE TABLE accountdetails (
    no BIGINT PRIMARY KEY,
    username VARCHAR(50),
    email VARCHAR(100),
    password VARCHAR(50),
    otp INT
);
```

### 3️⃣ Update Database Credentials in Java
```
jdbc:mysql://localhost:3306/account?user=root&&password=YOUR_PASSWORD
```

### 4️⃣ Compile & Run the Application
```bash
javac Main.java
java Main
```

---

## 📘 Application Workflow

### ⭐ Admin Workflow
1. Create Admin Account  
2. Login → Email + Password + OTP  
3. Access Admin Dashboard:
   - Update User  
   - Delete User  
   - View All Users  

---

### ⭐ User Workflow
1. Register using mobile, username, email & password  
2. Login via:
   - Mobile + Username + OTP  
   - OR Email + Password  
3. Access User Services:
   - Update Profile  
   - Delete Account  
   - View Profile  

---

## 📸 Screenshots


### 🏠 Main Menu  
![Main Menu](./Screenshots/mainpage.png)

### 🔐 Admin Login  
![Admin Login](./Screenshots/Adminlogin.png)

### 👤 User Login  
![User Login](./Screenshots/userlogin.png)

### ⚙️ Admin Dashboard  
![Admin Dashboard](./Screenshots/AdminPanel.png)

### 👤 User Dashboard  
![User Dashboard](./Screenshots/userPanel.png)

---

## 💠 Details

**Developer:** *Yemineni Nagavenkat*  
Feel free to reach out for improvements or collaboration.

---

## 📄 License

This project is open-source and free to modify or enhance.
