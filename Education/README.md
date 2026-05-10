# Edusphere: AI-Driven Academic Management System

Edusphere is a comprehensive desktop-based Academic Management System developed using Java Swing and Microsoft SQL Server. It integrates a local Large Language Model (Llama 3.1 8B) via the Ollama API to provide professors with a context-aware AI assistant for querying student data using natural language.

## Key Features

### Professor Portal
- Dashboard: Real-time overview of system status and total student count.
- Course Management: Full CRUD operations for academic courses, including safe deletion with relational integrity checks.
- Grade Management: Interface for viewing enrolled students and assigning/updating grades (A+ to F).
- AI Assistant: Local AI integration for natural language data analysis, student counting, and grade ranking.

### Student Portal
- Course Enrollment: Browsing and enrolling in courses offered by various professors.
- Grade Tracking: Monitoring enrollment status (In Progress/Completed) and viewing final grades.
- Course Withdrawal: Capability for students to drop courses dynamically.

## Technical Architecture

### Frontend
- Java Swing: Robust desktop application framework.
- FlatLaf: Modern "Darcula" look and feel for a professional UI experience.

### Backend
- Java (JDBC): Secure database connectivity and business logic.
- Multithreading: Asynchronous AI API calls to maintain UI responsiveness.

### Database
- Microsoft SQL Server: Relational database management system.
- Relational Schema: Optimized tables for Users, Courses, and Enrollments with enforced Foreign Key constraints.

### Artificial Intelligence
- Model: Llama 3.1 (8B).
- Platform: Ollama (Local API).
- Strategy: Retrieval-Augmented Generation (RAG) using structured data aggregation and prompt engineering (Numeric Ranking and Context Injection).

## Database Schema

The system utilizes three primary tables:
1. Users: Stores credentials and roles (Doctor/Student).
2. Courses: Stores course details and instructor assignments.
3. Enrollments: A junction table linking students to courses with status and grade tracking.

## Installation and Requirements

1. Java Development Kit (JDK) 8 or higher.
2. Microsoft SQL Server.
3. Ollama (with Llama 3.1 8B model).
4. FlatLaf library for the modern UI.

## Developers
Khalid Essam Abdallah Mohamed Mabrouk
Abdallah Mohamed Abdallah Awad
Ahmed Hussein Ahmed Shehata
Undergraduate Candidate, AI Engineerings
Damanhour University
