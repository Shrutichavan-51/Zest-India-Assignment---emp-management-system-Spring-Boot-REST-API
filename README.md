# Employee Management System - Spring Boot REST API

A secure Employee Management REST API built using Spring Boot, Spring Security, JWT Authentication, MySQL, and Maven.

---

# Project Features

- JWT Authentication & Authorization
- User Registration & Login
- Employee CRUD Operations
- Spring Security Integration
- MySQL Database Connectivity
- Pagination & Sorting
- RESTful APIs
- Maven Build Tool
- Layered Architecture

---

# Tech Stack

| Technology | Version |
|---|---|
| Java | 17 |
| Spring Boot | 3.x |
| Spring Security | Latest |
| JWT | Latest |
| MySQL | 8.x |
| Maven | Latest |
| Hibernate / JPA | Latest |
| Postman | API Testing |

---

# Project Structure

```bash
src/main/java/com/zest/employee_management
│
├── config
├── controller
├── entity
├── repository
├── security
├── service
└── EmployeeManagementApplication.java
```

---

# Setup Instructions

## 1. Clone Repository

```bash
git clone https://github.com/Shrutichavan-51/Zest-India-Assignment---emp-management-system-Spring-Boot-REST-API.git
```

---

## 2. Open Project

Open the project in:

- IntelliJ IDEA
- VS Code
- Eclipse

---

## 3. Configure MySQL Database

Create a MySQL database:

```sql
CREATE DATABASE employee_management;
```

---

## 4. Configure application.properties

Location:

```bash
src/main/resources/application.properties
```

Example configuration:

```properties
spring.application.name=employee-management

spring.datasource.url=jdbc:mysql://localhost:3306/employee_management
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=8080
```

---

# Run the Project

## Using Maven

```bash
mvn spring-boot:run
```

Application will start at:

```bash
http://localhost:8080
```

---

# Authentication APIs

## Register User

### Endpoint

```http
POST /api/auth/register
```

### Full URL

```bash
http://localhost:8080/api/auth/register
```

### Request Body

```json
{
  "username": "admin",
  "password": "password123"
}
```

### Response

```json
{
  "token": "your_jwt_token"
}
```

Save the token for future API requests.

---

# Employee APIs

All Employee APIs require Bearer Token Authentication.

---

## Create Employee

### Endpoint

```http
POST /api/employees
```

### Full URL

```bash
http://localhost:8080/api/employees
```

### Authorization

```text
Bearer Token
```

### Request Body

```json
{
  "name": "Rahul Sharma",
  "email": "rahul@example.com",
  "department": "Engineering",
  "position": "Software Developer",
  "salary": 75000.00,
  "dateOfJoining": "2024-01-15"
}
```

---

## Get All Employees

### Endpoint

```http
GET /api/employees
```

### Full URL

```bash
http://localhost:8080/api/employees
```

### Pagination Example

```bash
http://localhost:8080/api/employees?page=0&size=5&sortBy=name&direction=asc
```

---

## Get Employee By ID

### Endpoint

```http
GET /api/employees/{id}
```

### Example

```bash
http://localhost:8080/api/employees/1
```

---

## Update Employee

### Endpoint

```http
PUT /api/employees/{id}
```

### Example

```bash
http://localhost:8080/api/employees/1
```

### Request Body

```json
{
  "name": "Rahul Sharma",
  "email": "rahul.updated@example.com",
  "department": "Engineering",
  "position": "Senior Developer",
  "salary": 90000.00,
  "dateOfJoining": "2024-01-15"
}
```

---

## Delete Employee

### Endpoint

```http
DELETE /api/employees/{id}
```

### Example

```bash
http://localhost:8080/api/employees/1
```

---

# How to Set Bearer Token in Postman

1. Open Postman
2. Select API request
3. Click **Authorization** tab
4. Select **Bearer Token**
5. Paste JWT token
6. Click **Send**

---

# Testing APIs in Postman

Recommended order:

1. Register User
2. Copy JWT Token
3. Add Bearer Token
4. Create Employee
5. Get Employees
6. Update Employee
7. Delete Employee

---

# Database Tables

The project automatically creates:

- users
- employees

using Hibernate JPA.

---

# Maven Commands

## Clean Project

```bash
mvn clean
```

## Install Dependencies

```bash
mvn install
```

## Run Application

```bash
mvn spring-boot:run
```

---

# Security

- JWT-based Authentication
- Spring Security Protected APIs
- Stateless Session Management
- Password Encryption Supported

---

# API Testing using Postman

## Step 1 — Register User (Do this first, only once)

### Method
```http
POST
```

### URL
```bash
http://localhost:8080/api/auth/register
```

### Body → raw → JSON

```json
{
  "username": "admin",
  "password": "password123"
}
```

### Response
Copy the JWT token from the response.

---

# Step 2 — Create Employee

### Method
```http
POST
```

### URL
```bash
http://localhost:8080/api/employees
```

### Authorization
```text
Bearer Token → Paste your JWT token
```

### Body → raw → JSON

```json
{
  "name": "Rahul Sharma",
  "email": "rahul@example.com",
  "department": "Engineering",
  "position": "Software Developer",
  "salary": 75000.00,
  "dateOfJoining": "2024-01-15"
}
```

---

# Step 3 — Get All Employees

### Method
```http
GET
```

### URL
```bash
http://localhost:8080/api/employees
```

### Authorization
```text
Bearer Token → Paste your JWT token
```

### Pagination Example

```bash
http://localhost:8080/api/employees?page=0&size=5&sortBy=name&direction=asc
```

---

# Step 4 — Get One Employee

### Method
```http
GET
```

### URL
```bash
http://localhost:8080/api/employees/1
```

### Authorization
```text
Bearer Token → Paste your JWT token
```

---

# Step 5 — Update Employee

### Method
```http
PUT
```

### URL
```bash
http://localhost:8080/api/employees/1
```

### Authorization
```text
Bearer Token → Paste your JWT token
```

### Body → raw → JSON

```json
{
  "name": "Rahul Sharma",
  "email": "rahul.updated@example.com",
  "department": "Engineering",
  "position": "Senior Developer",
  "salary": 90000.00,
  "dateOfJoining": "2024-01-15"
}
```

---

# Step 6 — Delete Employee

### Method
```http
DELETE
```

### URL
```bash
http://localhost:8080/api/employees/1
```

### Authorization
```text
Bearer Token → Paste your JWT token
```

---

# How to Set Bearer Token in Postman

1. Open your request in Postman
2. Click the **Authorization** tab
3. Select **Bearer Token**
4. Paste your JWT token
5. Click **Send**

---

# Important Notes

- Every request except:
  - `/api/auth/register`
  - `/api/auth/login`

requires a Bearer Token.

- You get a fresh JWT token each time you call:

```bash
http://localhost:8080/api/auth/login
```

# Future Improvements

- Swagger API Documentation
- Role-Based Authentication
- Docker Support
- Unit & Integration Testing
- Deployment on AWS/Render/Railway

---

# Author

Developed by Shruti Chavan

GitHub Repository:

https://github.com/Shrutichavan-51/Zest-India-Assignment---emp-management-system-Spring-Boot-REST-API

---

# License

This project is developed for learning and assignment purposes.
