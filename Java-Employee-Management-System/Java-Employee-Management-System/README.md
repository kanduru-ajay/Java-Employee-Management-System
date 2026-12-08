# Employee Management System (Java + JDBC + MySQL)

A beginner-friendly console application to manage employee records using Core Java, JDBC and MySQL.

## Features
- Add an employee
- View all employees
- Search employee by ID
- Update employee salary
- Delete employee
- Uses `PreparedStatement` for parameterized SQL

## Requirements
- JDK 17 or later
- MySQL Server
- Maven
- IntelliJ IDEA, Eclipse or VS Code

## 1. Create the database
Open MySQL Workbench and run `database/schema.sql`.

## 2. Configure database credentials
Set environment variables before running:

Windows PowerShell:
```powershell
$env:DB_URL="jdbc:mysql://localhost:3306/employee_db"
$env:DB_USER="root"
$env:DB_PASSWORD="your_mysql_password"
```

macOS/Linux:
```bash
export DB_URL="jdbc:mysql://localhost:3306/employee_db"
export DB_USER="root"
export DB_PASSWORD="your_mysql_password"
```

If environment variables are not set, the application uses:
- URL: `jdbc:mysql://localhost:3306/employee_db`
- User: `root`
- Password: empty

Edit `DBConnection.java` if your local setup differs.

## 3. Run the application
From this project directory:
```bash
mvn clean compile
mvn exec:java
```

## Example menu
```text
===== EMPLOYEE MANAGEMENT SYSTEM =====
1. Add Employee
2. View All Employees
3. Search Employee by ID
4. Update Employee Salary
5. Delete Employee
0. Exit
```

## Concepts demonstrated
- Classes, objects, constructors and encapsulation
- Methods and exception handling
- JDBC connection management
- SQL CRUD operations
- PreparedStatement and ResultSet

## Suggested improvements
Add input validation, department table and department-wise reports.

> This is a learning project. Update the sample data and test all operations in your own environment before describing it as completed on your resume.
