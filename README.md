# Employee Leave Management System

A comprehensive Java-based Employee Leave Management System built with **Core Java**, **JDBC**, and **MySQL**. This project demonstrates professional software development practices including OOP principles, design patterns, and CRUD operations.

## 📋 Project Overview

The system automates employee leave requests and approvals in an enterprise environment. It features:

- **Employee Management**: Register, view, and manage employee profiles
- **Leave Request System**: Submit, view, and track leave requests
- **Admin Approval Workflow**: Review and approve/reject leave requests
- **Leave Balance Management**: Automatic deduction of leave balance upon approval
- **Role-based Access**: Separate interfaces for employees and administrators

## 🏗️ Architecture & Design Patterns

### OOP Principles
- **Encapsulation**: Data hiding with private attributes and public getters/setters
- **Abstraction**: Abstract database operations through DAO and Service layers
- **Inheritance**: Structured class hierarchies (if extended)
- **Polymorphism**: Method overriding in service implementations

### Design Patterns
- **DAO Pattern (Data Access Object)**: Separates data access logic from business logic
  - `EmployeeDAO.java`: Handles all employee database operations
  - `LeaveRequestDAO.java`: Manages leave request database operations
  - `AdminDAO.java`: Manages admin database operations

- **Service Layer**: Business logic abstraction
  - `EmployeeService.java`: Employee-related business operations
  - `AdminService.java`: Admin-related business operations

- **Singleton Pattern** (DB Connection): Single database connection manager
  - `DBConnection.java`: Centralized connection management

## 📁 Project Structure

```
emp/
├── src/
│   └── com/
│       └── elms/
│           ├── LeaveManagementSystem.java        # Main application entry point
│           ├── model/                             # Model classes (Entities)
│           │   ├── Employee.java                 # Employee entity
│           │   ├── LeaveRequest.java             # Leave request entity
│           │   └── Admin.java                    # Admin entity
│           ├── dao/                              # Data Access Objects (DAO Pattern)
│           │   ├── EmployeeDAO.java             # Employee CRUD operations
│           │   ├── LeaveRequestDAO.java         # Leave request CRUD operations
│           │   └── AdminDAO.java                # Admin operations
│           ├── service/                          # Business Logic Layer
│           │   ├── EmployeeService.java         # Employee business logic
│           │   └── AdminService.java            # Admin business logic
│           └── util/                             # Utility classes
│               └── DBConnection.java            # Database connection management
└── database/
    └── schema.sql                                # MySQL database schema
```

## 🔧 Technology Stack

- **Language**: Core Java
- **Database**: MySQL
- **JDBC Driver**: MySQL Connector/J
- **Build Tool**: Java Compiler (javac)
- **IDE**: Visual Studio Code

## 📦 Requirements

- **Java JDK 8 or higher**
- **MySQL Server 5.7 or higher**
- **MySQL Connector/J (mysql-connector-java.jar)**

## 🚀 Setup Instructions

### 1. Database Setup

```sql
-- Run the schema.sql file to create database and tables
mysql -u root -p < database/schema.sql
```

**Default Database Credentials:**
- Host: localhost
- Port: 3306
- Database: emp_leave_management
- User: root
- Password: root

Update these credentials in `DBConnection.java` if needed:

```java
private static final String DB_URL = "jdbc:mysql://localhost:3306/emp_leave_management";
private static final String DB_USER = "root";
private static final String DB_PASSWORD = "root";
```

### 2. MySQL Connector Setup

Download MySQL Connector/J and add to classpath:
- [Download MySQL Connector](https://dev.mysql.com/downloads/connector/j/)

### 3. Compile the Project

```bash
# Navigate to project directory
cd emp

# Compile all Java files
javac -d . src/com/elms/**/*.java
```

### 4. Run the Application

```bash
# From the emp directory
java -cp .:mysql-connector-java-x.x.x.jar com.elms.LeaveManagementSystem
```

## 🎯 Features & CRUD Operations

### Employee Features

1. **Login**: Authentication using Employee ID and password
2. **Submit Leave Request**:
   - Specify leave dates and type
   - Automatic leave balance validation
   - Status tracking (PENDING, APPROVED, REJECTED)

3. **View Leave Requests**: Track all submitted requests
4. **View Leave Balance**: Check available leaves
5. **View Profile**: View personal details

**SQL Operations**:
```sql
-- CREATE: Insert new employee
INSERT INTO employee (emp_id, emp_name, email, ...) VALUES (?, ?, ?, ...);

-- READ: Get employee by ID
SELECT * FROM employee WHERE emp_id = ?;

-- UPDATE: Update leave balance
UPDATE employee SET leave_balance = ? WHERE emp_id = ?;

-- DELETE: Remove employee
DELETE FROM employee WHERE emp_id = ?;
```

### Admin Features

1. **Login**: Authentication using Admin ID and password
2. **View Pending Requests**: Approve/reject workflow
3. **Approve Leave Request**:
   - Add approval comments
   - Automatic leave balance deduction

4. **Reject Leave Request**: With rejection reasons
5. **View All Requests**: Filter by employee or status
6. **Manage Employees**: View and set leave balances
7. **Leave Balance Control**: Manually adjust employee leave balances

**SQL Operations**:
```sql
-- CREATE: Submit leave request
INSERT INTO leave_request (...) VALUES (...);

-- READ: Get pending requests
SELECT * FROM leave_request WHERE status = 'PENDING';

-- UPDATE: Approve/reject request
UPDATE leave_request SET status = ?, approver_comments = ? WHERE request_id = ?;

-- DELETE: Cancel leave request
DELETE FROM leave_request WHERE request_id = ?;
```

## 📊 Database Schema

### Employee Table
| Column | Type | Description |
|--------|------|-------------|
| emp_id | INT (PK) | Employee ID |
| emp_name | VARCHAR(100) | Employee name |
| email | VARCHAR(100) | Email address |
| department | VARCHAR(50) | Department |
| salary | DOUBLE | Salary |
| password | VARCHAR(50) | Login password |
| leave_balance | INT | Remaining leave days |
| created_at | TIMESTAMP | Account creation date |

### LeaveRequest Table
| Column | Type | Description |
|--------|------|-------------|
| request_id | INT (PK, AI) | Request ID |
| emp_id | INT (FK) | Employee ID |
| start_date | DATE | Leave start date |
| end_date | DATE | Leave end date |
| leave_type | VARCHAR(50) | Type of leave |
| reason | VARCHAR(500) | Reason for leave |
| status | VARCHAR(20) | PENDING/APPROVED/REJECTED |
| request_date | DATE | Request submission date |
| approver_comments | VARCHAR(500) | Admin comments |

### Admin Table
| Column | Type | Description |
|--------|------|-------------|
| admin_id | INT (PK) | Admin ID |
| admin_name | VARCHAR(100) | Admin name |
| email | VARCHAR(100) | Email address |
| department | VARCHAR(50) | Department |
| password | VARCHAR(50) | Login password |

## 👤 Sample Credentials

### Employee Credentials:
```
ID: 101  | Password: pass123  | Name: John Doe
ID: 102  | Password: pass123  | Name: Jane Smith
ID: 103  | Password: pass123  | Name: Michael Johnson
ID: 104  | Password: pass123  | Name: Sarah Williams
ID: 105  | Password: pass123  | Name: Robert Brown
```

### Admin Credentials:
```
ID: 1001 | Password: admin123 | Name: Alice Manager
ID: 1002 | Password: admin123 | Name: Bob Approver
ID: 1003 | Password: admin123 | Name: Charlie Director
```

## 🎓 Learning Outcomes

This project strengthens understanding of:

- **Java Fundamentals**: Classes, objects, packages, and inheritance
- **Database Concepts**: 
  - SQL CRUD operations
  - Relationships (Foreign Keys)
  - Indexing and optimization
  - Transactions
  
- **JDBC**: 
  - Database connectivity
  - PreparedStatements for SQL injection prevention
  - Result set mapping
  
- **OOP Principles**:
  - Encapsulation: Private data with public accessors
  - Abstraction: DAO and Service layers hide complexity
  - Single Responsibility: Each class has one clear purpose
  
- **Design Patterns**:
  - DAO Pattern: Data access abstraction
  - Service Layer: Business logic separation
  - Utility Pattern: Reusable components
  
- **Software Engineering**:
  - Code organization and structure
  - Error handling and validation
  - Business logic implementation
  - Enterprise-level system design

## 🔐 Security Considerations

- **Password Storage**: Currently stored as plain text (implement hashing in production)
- **SQL Injection Prevention**: Using PreparedStatements
- **Input Validation**: Business logic validates all inputs
- **Access Control**: Role-based access (Employee vs Admin)

**For Production**:
- Implement bcrypt or similar for password hashing
- Add SSL/TLS for data transmission
- Implement role-based access control (RBAC)
- Add audit logging

## 🐛 Error Handling

The system includes comprehensive error handling:
- Database connection failures
- Invalid input validation
- Leave balance verification
- Date validation
- Status-based operation restrictions

## 📝 Usage Example

```java
// Employee submitting leave request
EmployeeService employeeService = new EmployeeService();
LocalDate startDate = LocalDate.of(2026, 1, 20);
LocalDate endDate = LocalDate.of(2026, 1, 22);
employeeService.submitLeaveRequest(101, startDate, endDate, "Casual Leave", "Personal work");

// Admin approving request
AdminService adminService = new AdminService();
adminService.approveLeaveRequest(1, "Approved by Alice Manager");

// View leave balance
int balance = employeeService.getLeaveBalance(101);
System.out.println("Remaining leave: " + balance + " days");
```

## 🚀 Future Enhancements

- Web-based UI (JSP/Servlet or Spring Boot)
- Email notifications for leave request status
- Leave type categories (Sick, Casual, Annual, etc.)
- Attendance tracking integration
- Holiday management
- Batch leave processing
- Advanced reporting and analytics
- Mobile app integration

## 📚 References

- [JDBC Tutorial](https://docs.oracle.com/javase/tutorial/jdbc/)
- [MySQL Documentation](https://dev.mysql.com/doc/)
- [Java OOP Concepts](https://docs.oracle.com/javase/tutorial/java/concepts/)
- [Design Patterns](https://refactoring.guru/design-patterns)

## 📄 License

This project is open source and available for educational purposes.

## 👨‍💻 Author

Developed as a comprehensive learning project for mastering Java, DBMS, and enterprise software development.

---

**Happy Coding!** 🎉
