# 🎓 Student Registration Form

A **Java-based Student Registration System** built using **Core Java, JDBC, MySQL, and OOP principles**. The project follows a clean **DAO → Service → Validation → Model** architecture to keep database operations, business logic, validation, and data models separated and maintainable.

The application allows users to register, search, update, delete, and manage student records while applying custom validation and exception handling.

---

## 🚀 Features

* ➕ Add a new student
* 🔍 Search student by Roll Number
* 📋 Display all registered students
* ✏️ Update student details
* 🗑️ Delete a student
* 🆔 Automatic student roll-number generation
* ✅ Input validation for:

    * Student name
    * Age
    * Email
    * Phone number
* ⚠️ Custom exception handling
* 🗄️ MySQL database integration using JDBC
* 🔐 Prepared statements for database operations
* 🧩 DAO and Service layer architecture
* 📦 Clean package-based project structure

---

## 🛠️ Technologies Used

| Technology        | Purpose                 |
| ----------------- | ----------------------- |
| **Java**          | Application development |
| **JDBC**          | Database connectivity   |
| **MySQL**         | Data persistence        |
| **OOP**           | Application design      |
| **IntelliJ IDEA** | Development environment |
| **Git & GitHub**  | Version control         |

---

## 🏗️ Project Architecture

The project follows a layered architecture:

```text
Main
 │
 ▼
Service Layer
 │
 ▼
DAO Layer
 │
 ▼
Database
```

Validation and exception handling are applied across the application where required.

### Layers

**Model**

* Represents application data.
* Contains the `Student` class.

**Validation**

* Contains `StudentValidator`.
* Validates student information before processing.

**Service**

* Contains business logic.
* `IStudentService` defines service operations.
* `StudentServiceImpl` implements those operations.

**DAO**

* Responsible for database operations.
* `IStudentDAO` defines database operations.
* `StudentDAOImpl` implements JDBC queries.

**Database**

* Contains `DatabaseConnection`.
* Manages the connection between Java and MySQL.

**Exceptions**

* Contains custom runtime exceptions for invalid input and missing students.

---

## 📁 Project Structure

```text
StudentRegistrationForm/
│
├── src/
│   │
│   ├── DAO/
│   │   ├── IStudentDAO.java
│   │   └── StudentDAOImpl.java
│   │
│   ├── Database/
│   │   └── DatabaseConnection.java
│   │
│   ├── Exceptions/
│   │   ├── InvalidAgeException.java
│   │   ├── InvalidEmailException.java
│   │   ├── InvalidNameException.java
│   │   ├── InvalidPhoneNumberException.java
│   │   └── StudentNotFoundException.java
│   │
│   ├── Models/
│   │   └── Student.java
│   │
│   ├── Service/
│   │   ├── IStudentService.java
│   │   └── StudentServiceImpl.java
│   │
│   ├── Validation/
│   │   └── StudentValidator.java
│   │
│   └── Main.java
│
├── README.md
└── StudentRegistrationForm.iml
```

---

## 🗄️ Database

The application uses **MySQL** to store student information.

Example `Students` table:

```sql
CREATE DATABASE StudentRegistration;

USE StudentRegistration;

CREATE TABLE Students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    rollNumber VARCHAR(20) UNIQUE NOT NULL,
    class VARCHAR(20),
    section VARCHAR(10),
    email_Id VARCHAR(100) UNIQUE NOT NULL,
    age INT,
    phoneNumber VARCHAR(15),
    gender VARCHAR(20)
);
```

> Make sure the database and table exist before running the application.

---

## 🔌 Database Configuration

Update the database credentials in:

```text
src/Database/DatabaseConnection.java
```

Example:

```java
private static final String URL =
        "jdbc:mysql://localhost:3306/StudentRegistration";

private static final String USER = "root";

private static final String PASSWORD = "your_password";
```

Replace `your_password` with your local MySQL password.

---

## 🧪 Validation

The application performs validation before storing student information.

### Name Validation

* Name cannot be empty.
* Name should contain valid characters.

### Age Validation

* Age must be within the allowed range.
* Invalid age results in `InvalidAgeException`.

### Email Validation

* Email must follow a valid email format.
* Invalid email results in `InvalidEmailException`.

### Phone Number Validation

* Phone number must contain the required number of digits.
* Invalid phone number results in `InvalidPhoneNumberException`.

---

## ⚠️ Custom Exceptions

The project uses custom exceptions to make error handling more meaningful.

```text
Exceptions/
│
├── InvalidAgeException
├── InvalidEmailException
├── InvalidNameException
├── InvalidPhoneNumberException
└── StudentNotFoundException
```

For example:

```java
if (phoneNumber.length() != 10) {
    throw new InvalidPhoneNumberException(
            "Invalid phone number!"
    );
}
```

This makes validation failures easier to understand and handle.

---

## 🆔 Roll Number Generation

Student roll numbers are generated automatically.

Example:

```text
STU001
STU002
STU003
STU004
...
```

The application retrieves the last roll number from the database and generates the next sequential roll number.

For example:

```text
Last Roll Number → STU005
New Roll Number  → STU006
```

This prevents users from manually entering duplicate roll numbers.

---

## 🔐 JDBC & PreparedStatement

Database operations are implemented using JDBC.

The project uses `PreparedStatement` instead of directly concatenating user input into SQL queries.

Example:

```java
String sql = """
        INSERT INTO Students
        (name, rollNumber, class, section, email_Id, age, phoneNumber, gender)
        VALUES (?, ?, ?, ?, ?, ?, ?, ?)
        """;

PreparedStatement preparedStatement =
        connection.prepareStatement(sql);
```

Using `PreparedStatement` provides safer and cleaner database operations and helps protect against SQL injection.

---

## 🔄 Application Flow

```text
User
 │
 ▼
Main
 │
 ▼
StudentServiceImpl
 │
 ├──► StudentValidator
 │
 ▼
StudentDAOImpl
 │
 ▼
DatabaseConnection
 │
 ▼
MySQL Database
```

For example, when adding a student:

```text
User enters student details
          ↓
StudentValidator validates data
          ↓
Service layer processes business logic
          ↓
DAO creates SQL query
          ↓
PreparedStatement executes query
          ↓
Student stored in MySQL
```

---

## 🧠 OOP Concepts Used

This project demonstrates several important Java concepts:

* **Encapsulation**
* **Abstraction**
* **Interfaces**
* **Inheritance**
* **Polymorphism**
* **Exception Handling**
* **Collections**
* **Layered Architecture**
* **Separation of Concerns**

For example:

```java
public interface IStudentDAO {
    void addStudent(Student student);
}
```

The implementation is separated from the interface:

```java
public class StudentDAOImpl implements IStudentDAO {
    // DAO implementation
}
```

This makes the application easier to maintain and extend.

---

## ▶️ How to Run

### 1. Clone the repository

```bash
git clone https://github.com/your-username/StudentRegistrationForm.git
```

### 2. Open the project

Open the project in **IntelliJ IDEA**.

### 3. Configure MySQL

Create the database and `Students` table using the SQL provided above.

### 4. Configure database credentials

Update:

```text
DatabaseConnection.java
```

with your MySQL username and password.

### 5. Add MySQL JDBC Driver

Make sure the **MySQL Connector/J** dependency is available in the project.

### 6. Run the application

Run:

```text
Main.java
```

---

## 📌 Example Student Data

```text
Name        : Rajat Kumar
Roll Number : STU001
Class       : B.Tech
Section     : A
Email       : rajat@example.com
Age         : 21
Phone       : 9876543210
Gender      : Male
```

---

## 🎯 Learning Objectives

This project was developed to strengthen practical understanding of:

* Core Java
* Object-Oriented Programming
* JDBC
* MySQL
* CRUD operations
* DAO design pattern
* Service layer architecture
* Input validation
* Custom exceptions
* Prepared statements
* Clean code organization
* Database-driven Java applications

---

## 🔮 Future Improvements

Possible future enhancements include:

* [ ] Add a graphical user interface using JavaFX
* [ ] Add login and authentication
* [ ] Add pagination for student records
* [ ] Add advanced search and filtering
* [ ] Add sorting by name, age, or roll number
* [ ] Add logging using SLF4J/Logback
* [ ] Add JUnit test cases
* [ ] Add Maven/Gradle dependency management
* [ ] Add Spring Boot REST API
* [ ] Add API documentation using Swagger/OpenAPI
* [ ] Dockerize the application
* [ ] Deploy the application with a cloud-hosted database

---

## 📚 Design Pattern

The project primarily follows the **DAO (Data Access Object) Design Pattern**.

The DAO layer abstracts database-related operations from the rest of the application.

```text
Service
   │
   ▼
IStudentDAO
   │
   ▼
StudentDAOImpl
   │
   ▼
MySQL
```

This prevents SQL and database-specific code from being scattered throughout the application.

---

## 👨‍💻 Author

**Rajat Kumar**

B.Tech Computer Science & Engineering

---

