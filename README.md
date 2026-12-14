# Employee User Management System

A web-based Employee User Management System developed using Java Spring Boot, MySQL, Thymeleaf and Bootstrap.

## Project Overview

The Employee User Management System is designed to simplify employee information management and user account administration. It provides an interface to manage employee records, roles, permissions and user accounts.

## Objectives

- Manage employee information efficiently.
- Create and manage user accounts.
- Organize employees using roles.
- Assign permissions to different roles.
- Provide secure user authentication.
- Improve employee data management.

## Technologies Used

| Component | Technology |
|---|---|
| Programming Language | Java 21 |
| Backend | Spring Boot |
| Frontend | HTML, CSS, Bootstrap 5, Thymeleaf |
| Database | MySQL |
| ORM | Spring Data JPA / Hibernate |
| Security | Spring Security |
| Build Tool | Maven |
| IDE | IntelliJ IDEA |
| Version Control | Git and GitHub |

## Main Modules

### 1. Employee Management
- Add employees.
- View employee records.
- Update employee information.
- Delete employee records.
- Search employees.

### 2. Role Management
- Create roles.
- Update roles.
- Delete roles.
- Assign permissions to roles.

### 3. Permission Management
- Create permissions.
- View permissions.
- Manage available permissions.

### 4. User Account Management
- Create user accounts.
- Link accounts with employee records.
- Assign roles to users.
- Secure password storage using BCrypt.

### 5. Authentication
- Login and logout.
- Database-based user authentication.
- Spring Security integration.

## Database Design

The application uses MySQL with the following main tables:

- employees
- user_accounts
- roles
- permissions
- role_permissions

## Project Architecture

The project follows a layered architecture:

- Entity Layer: Database entities.
- Repository Layer: Database operations.
- Service Layer: Business logic.
- Controller Layer: Handles HTTP requests.
- Configuration Layer: Application and security configuration.
- Template Layer: Thymeleaf user interface.

## Installation and Setup

### Prerequisites

- Java JDK 21
- IntelliJ IDEA
- MySQL Server
- Maven

### Steps

1. Clone the repository:

   `git clone https://github.com/StrangeRatan/Employee-User-Management-System.git`

2. Open the project in IntelliJ IDEA.

3. Create a MySQL database:

   `CREATE DATABASE employee_user_management;`

4. Configure database credentials in `application.properties`.

5. Run the Spring Boot application.

6. Open the application:

   `http://localhost:8080`

## Future Enhancements

- Complete permission-based authorization.
- Employee profile management.
- Advanced search and filtering.
- Dashboard analytics.
- Integration with HR and payroll systems.
- Automated testing and deployment.

## Author

Ratan Kumar Yadav

MBA Final Semester Project
