# Employee Payroll Management System
A Java-based Employee Payroll Management System built using layered architecture (Model–DAO–Service) with JDBC and MySQL.  
The system includes authentication, role-based access control, payroll processing, salary validation, and PDF payslip generation.

## Tech Stack
- Java (Core Java, OOP)
- JDBC
- MySQL
- iText (PDF generation)
- IntelliJ IDEA


## Architecture
The project follows a clean layered architecture:
- Model Layer – Entity classes (Employee, Salary, User)
- DAO Layer – Database operations using JDBC
- Service Layer – Business logic and validations
- Main Layer – Console-based UI

This separation improves maintainability and scalability.


## Features

### Authentication & Authorization
- Login system

### Employee Management
- Add Employee
- View Employees
- Update Employee
- Delete Employee
- Search Employee

### Payroll Module
- Salary processing
- Salary validations
- Salary history tracking
- Net salary calculation
- Payslip generation

### PDF Generation
- Export employee payslip to PDF using iText

### Business Logic Validations
- Salary cannot be negative
- Allowances & deductions checks
- Duplicate prevention
- Secure login validation


## Database
MySQL database with tables:
- employee
- salary
- users
- department

> Note: Update DB credentials inside DBConnection.java before running.


## Database Schema

### employee
- emp_id (Primary Key)
- emp_name
- email
- designation
- dept_id (Foreign Key → department.dept_id)
- join_date (default = curdate() )
- status

### salary
- salary_id (Primary Key)
- emp_id (Foreign Key → employee.emp_id)
- basic_salary
- bonus
- deductions
- net_salary
- pay_date (default = curdate() )

### users
- user_id (Primary Key)
- username
- password
- role (ADMIN / USER)

### department
- dept_id (Primary Key)
- dept_name


## How To Run
1. Clone the repository
2. Open in IntelliJ IDEA
3. Configure MySQL database
4. Update DB credentials in DBConnection.java
5. Run MainApp.java


## Concepts Demonstrated
- Object-Oriented Programming (OOP)
- Layered Architecture
- JDBC
- SQL Joins & Aggregation
- Exception Handling
- Input Validation
- File Handling (PDF)

## Author
Ankit Soni  
B.Tech Graduate (2025)  
Aspiring Java Backend Developer
