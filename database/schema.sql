-- =====================================================
-- Employee Leave Management System - Database Schema
-- =====================================================

-- Create database
CREATE DATABASE IF NOT EXISTS emp_leave_management;
USE emp_leave_management;

-- =====================================================
-- EMPLOYEE TABLE
-- =====================================================
CREATE TABLE IF NOT EXISTS employee (
    emp_id INT PRIMARY KEY,
    emp_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    department VARCHAR(50) NOT NULL,
    salary DOUBLE NOT NULL,
    password VARCHAR(50) NOT NULL,
    leave_balance INT DEFAULT 20,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- =====================================================
-- ADMIN TABLE
-- =====================================================
CREATE TABLE IF NOT EXISTS admin (
    admin_id INT PRIMARY KEY,
    admin_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    department VARCHAR(50) NOT NULL,
    password VARCHAR(50) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- =====================================================
-- LEAVE REQUEST TABLE
-- =====================================================
CREATE TABLE IF NOT EXISTS leave_request (
    request_id INT AUTO_INCREMENT PRIMARY KEY,
    emp_id INT NOT NULL,
    start_date DATE NOT NULL,
    end_date DATE NOT NULL,
    leave_type VARCHAR(50) NOT NULL,
    reason VARCHAR(500),
    status VARCHAR(20) DEFAULT 'PENDING',
    request_date DATE NOT NULL,
    approver_comments VARCHAR(500),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (emp_id) REFERENCES employee(emp_id) ON DELETE CASCADE,
    INDEX idx_emp_id (emp_id),
    INDEX idx_status (status),
    INDEX idx_request_date (request_date)
);

-- =====================================================
-- SAMPLE DATA - EMPLOYEES
-- =====================================================
INSERT INTO employee (emp_id, emp_name, email, department, salary, password, leave_balance) 
VALUES 
    (101, 'John Doe', 'john.doe@company.com', 'IT', 50000, 'pass123', 20),
    (102, 'Jane Smith', 'jane.smith@company.com', 'HR', 45000, 'pass123', 18),
    (103, 'Michael Johnson', 'michael.johnson@company.com', 'Finance', 55000, 'pass123', 15),
    (104, 'Sarah Williams', 'sarah.williams@company.com', 'IT', 52000, 'pass123', 20),
    (105, 'Robert Brown', 'robert.brown@company.com', 'Marketing', 48000, 'pass123', 19);

-- =====================================================
-- SAMPLE DATA - ADMINS
-- =====================================================
INSERT INTO admin (admin_id, admin_name, email, department, password) 
VALUES 
    (1001, 'Alice Manager', 'alice.manager@company.com', 'IT', 'admin123'),
    (1002, 'Bob Approver', 'bob.approver@company.com', 'HR', 'admin123'),
    (1003, 'Charlie Director', 'charlie.director@company.com', 'Management', 'admin123');

-- =====================================================
-- SAMPLE DATA - LEAVE REQUESTS
-- =====================================================
INSERT INTO leave_request (emp_id, start_date, end_date, leave_type, reason, status, request_date, approver_comments) 
VALUES 
    (101, '2026-01-20', '2026-01-22', 'Casual Leave', 'Personal work', 'PENDING', '2026-01-14', NULL),
    (102, '2026-01-15', '2026-01-17', 'Sick Leave', 'Medical appointment', 'APPROVED', '2026-01-13', 'Approved'),
    (103, '2026-02-01', '2026-02-05', 'Annual Leave', 'Vacation', 'PENDING', '2026-01-14', NULL),
    (104, '2026-01-25', '2026-01-26', 'Casual Leave', 'Family work', 'REJECTED', '2026-01-12', 'Insufficient coverage'),
    (105, '2026-03-10', '2026-03-15', 'Annual Leave', 'Vacation planned', 'PENDING', '2026-01-14', NULL);

-- =====================================================
-- DISPLAY TABLES (VERIFICATION)
-- =====================================================
SELECT '=== EMPLOYEE TABLE ===' as '';
SELECT * FROM employee;

SELECT '=== ADMIN TABLE ===' as '';
SELECT * FROM admin;

SELECT '=== LEAVE REQUEST TABLE ===' as '';
SELECT * FROM leave_request;
