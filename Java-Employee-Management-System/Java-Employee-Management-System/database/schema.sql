CREATE DATABASE IF NOT EXISTS employee_db;
USE employee_db;

CREATE TABLE IF NOT EXISTS employees (
    emp_id INT PRIMARY KEY AUTO_INCREMENT,
    emp_name VARCHAR(100) NOT NULL,
    email VARCHAR(120) NOT NULL UNIQUE,
    department VARCHAR(60) NOT NULL,
    salary DECIMAL(10,2) NOT NULL
);

INSERT INTO employees (emp_name, email, department, salary)
VALUES
('Aarav Kumar', 'aarav@example.com', 'IT', 42000.00),
('Priya Sharma', 'priya@example.com', 'HR', 38000.00),
('Rahul Reddy', 'rahul@example.com', 'Finance', 45000.00)
ON DUPLICATE KEY UPDATE email = VALUES(email);
