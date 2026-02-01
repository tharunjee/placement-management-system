# Placement Management System

A Java Swing-based desktop application for managing student placements and company eligibility checks.

## Features

- **Admin Panel**
  - Admin login with password hashing
  - Add/Update/Delete companies
  - Manage student records
  - View all registered students

- **User Panel**
  - Student registration
  - Eligibility checking against companies
  - Skill-based matching
  - CGPA and arrears validation

## Technologies Used

- Java Swing (GUI)
- MySQL Database
- JDBC for database connectivity

## Prerequisites

- Java JDK 8 or higher
- MySQL Server
- MySQL Connector/J (included as `mysql-connector-j-9.5.0.jar`)

## Setup Instructions

### 1. Database Setup

Create a MySQL database named `placementdb`:

```sql
CREATE DATABASE placementdb;
USE placementdb;

-- Admin table
CREATE TABLE admin (
    admin_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL
);

-- Company table
CREATE TABLE company (
    company_id INT AUTO_INCREMENT PRIMARY KEY,
    company_name VARCHAR(100) NOT NULL,
    min_cgpa DECIMAL(3,2) NOT NULL,
    min_arrears INT NOT NULL,
    required_skills VARCHAR(255)
);

-- Student table
CREATE TABLE student (
    student_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    cgpa DECIMAL(3,2) NOT NULL,
    arrears INT NOT NULL,
    skills VARCHAR(255),
    contact VARCHAR(50)
);
```

### 2. Configure Database Connection

1. Copy the example file:
   ```bash
   cp db.properties.example db.properties
   ```

2. Edit `db.properties` with your credentials:
   ```properties
   db.url=jdbc:mysql://localhost:3306/placementdb
   db.username=your_username
   db.password=your_password
   ```

**Note:** `db.properties` is excluded from Git for security. Use `db.properties.example` as a template.

### 3. Compile and Run

**Compile:**
```bash
javac -cp "mysql-connector-j-9.5.0.jar" *.java
```

**Run:**
```bash
java -cp ".;mysql-connector-j-9.5.0.jar" HomeUI
```

*(On Linux/Mac, use `:` instead of `;` in the classpath)*

## Project Structure

```
├── HomeUI.java              # Main entry point
├── AdminLoginUI.java         # Admin login interface
├── AdminMenuUI.java         # Admin menu
├── AdminDashboardUI.java    # Add company interface
├── ManageCompanyUI.java     # Manage companies
├── ManageStudentsUI.java    # Manage students
├── UserUI.java              # Student eligibility check
├── AdminDAO.java            # Admin data access
├── CompanyDAO.java         # Company data access
├── StudentDAO.java         # Student data access
├── DBConnection.java       # Database connection utility
├── PasswordUtil.java       # Password hashing utility
├── ValidationUtil.java     # Input validation utility
├── Company.java            # Company model
├── Student.java            # Student model
├── db.properties           # Database configuration
└── mysql-connector-j-9.5.0.jar  # MySQL connector
```

## Security Features

- ✅ Password hashing (SHA-256)
- ✅ Database credentials in properties file
- ✅ Input validation
- ✅ SQL injection prevention (PreparedStatement)
- ✅ Proper resource management (try-with-resources)

## Usage

1. **Start the application** - Run `HomeUI.java`
2. **Admin Login** - Use admin credentials to manage companies and students
3. **User Login** - Students can check their eligibility for companies

## Features Implemented

- ✅ Secure password storage
- ✅ Input validation (CGPA, phone, email)
- ✅ User-friendly error messages
- ✅ Resource leak prevention
- ✅ Database connection pooling ready

## Author

Developed as a mini project for placement management system.

## License

This project is open source and available for educational purposes.
