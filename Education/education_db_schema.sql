-- Database Schema for Edusphere Project

CREATE DATABASE education_db;
GO

USE education_db;
GO

-- Users Table: Stores both Students and Doctors
CREATE TABLE Users (
    user_id VARCHAR(50) PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(50) NOT NULL,
    role VARCHAR(20) NOT NULL, -- 'doctor' or 'student'
    name VARCHAR(100) NOT NULL
);

-- Courses Table: Stores Course information and the assigned Doctor
CREATE TABLE Courses (
    course_id INT IDENTITY(1,1) PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    course_code VARCHAR(50) UNIQUE NOT NULL,
    max_students INT NOT NULL,
    doctor_name VARCHAR(100) NOT NULL
);

-- Enrollments Table: Junction table for Student-Course relationships
CREATE TABLE Enrollments (
    enrollment_id INT IDENTITY(1,1) PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    course_id INT NOT NULL,
    status VARCHAR(50) DEFAULT 'In Progress',
    grade VARCHAR(5) DEFAULT '-',
    CONSTRAINT FK_Course FOREIGN KEY (course_id) REFERENCES Courses(course_id)
);
