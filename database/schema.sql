-- College Management System - Database Schema

CREATE DATABASE IF NOT EXISTS college_management;
USE college_management;

DROP TABLE IF EXISTS students;
CREATE TABLE students (
    student_id INT(11) AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    department VARCHAR(50) NOT NULL
);
