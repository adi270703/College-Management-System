# College Management System

A straightforward, console-based Java application built with JDBC and MySQL to manage student records. This project focuses on core object-oriented programming principles and fundamental database connectivity.

## 🎯 Features
*   **Interactive Console UI:** Simple menu-driven interface for system navigation.
*   **CRUD Operations:** Complete functionality to Create, Read, Update, and Delete student records.
*   **MySQL Integration:** Persistent data storage using JDBC PreparedStatement to prevent SQL injection.

## 🛠️ Tech Stack
*   **Language:** Java
*   **Database:** MySQL Server
*   **API:** JDBC (Java Database Connectivity)
*   **IDE:** Eclipse

## 📁 Project Structure
src/com/college/system/
├── DBConnection.java       # Manages MySQL database connection
├── Student.java            # POJO class representing a student entity
├── StudentManager.java     # Contains core CRUD logic and SQL queries
└── Main.java               # Console menu and user input handling

## ⚡ Quick Start
1. **Clone the repository:** git clone https://github.com/adi270703/College-Management-System.git
2. **Database Setup:** Run the SQL script located in database/schema.sql in your MySQL environment.
3. **Configure Connection:** Open DBConnection.java and update the PASSWORD variable with your local MySQL password.
4. **Run:** Execute Main.java in your IDE.

## 👨‍💻 Author
**Aditya Sharma**
*   **Location:** Bangalore, India
*   **Email:** adi.sharma2713@gmail.com
*   **GitHub:** [@adi270703](https://github.com/adi270703)
