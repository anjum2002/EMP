# Setup Guide - Employee Leave Management System

## Quick Start

### Prerequisites
- Java JDK 8 or higher
- MySQL Server 5.7 or higher
- MySQL Connector/J

### Step 1: Install MySQL Connector

1. Download [MySQL Connector/J](https://dev.mysql.com/downloads/connector/j/)
2. Extract and copy `mysql-connector-java-x.x.x.jar` to your project directory

### Step 2: Create Database

1. Open MySQL command line:
   ```bash
   mysql -u root -p
   ```

2. Run the schema file:
   ```bash
   source database/schema.sql
   ```

   Or copy-paste the SQL commands from `database/schema.sql`

### Step 3: Verify Database Setup

```sql
USE emp_leave_management;
SHOW TABLES;
SELECT COUNT(*) FROM employee;
```

You should see 3 tables: `employee`, `admin`, `leave_request`

### Step 4: Compile Java Code

```bash
cd emp
javac -d . src/com/elms/**/*.java
```

### Step 5: Run Application

```bash
java -cp .:mysql-connector-java-8.0.33.jar com.elms.LeaveManagementSystem
```

**On Windows**, use semicolon instead of colon:
```bash
java -cp .;mysql-connector-java-8.0.33.jar com.elms.LeaveManagementSystem
```

## Troubleshooting

### Issue: "JDBC Driver not found"
- **Solution**: Ensure MySQL Connector JAR is in classpath
- Add `-cp .:mysql-connector-java-x.x.x.jar` to java command

### Issue: "Access denied for user 'root'@'localhost'"
- **Solution**: Update DB credentials in `src/com/elms/util/DBConnection.java`
- Update username and password to match your MySQL setup

### Issue: "Database 'emp_leave_management' doesn't exist"
- **Solution**: Run the schema.sql file to create database
- Verify connection parameters in DBConnection.java

### Issue: "Cannot find symbol" during compilation
- **Solution**: Ensure you're in the `emp` directory
- Use correct package structure: `src/com/elms/...`

## Database Connection Parameters

File: `src/com/elms/util/DBConnection.java`

```java
private static final String DB_DRIVER = "com.mysql.cj.jdbc.Driver";
private static final String DB_URL = "jdbc:mysql://localhost:3306/emp_leave_management";
private static final String DB_USER = "root";
private static final String DB_PASSWORD = "root";
```

Update these if your MySQL setup is different.

## Test the Application

### Employee Test:
1. Login with ID: `101`, Password: `pass123`
2. Try submitting a leave request from 2026-01-20 to 2026-01-22
3. View your leave requests
4. Check leave balance

### Admin Test:
1. Login with ID: `1001`, Password: `admin123`
2. View pending requests
3. Approve or reject requests
4. View all employees

## File Locations

```
emp/
├── src/com/elms/           # Java source code
├── database/schema.sql     # MySQL database script
├── README.md              # Project documentation
└── SETUP.md              # This file
```

## Common Commands

```bash
# Navigate to project
cd c:\Users\USER_1\Desktop\emp

# Compile
javac -d . src/com/elms/**/*.java

# Run (Linux/Mac)
java -cp .:mysql-connector-java-8.0.33.jar com.elms.LeaveManagementSystem

# Run (Windows)
java -cp .;mysql-connector-java-8.0.33.jar com.elms.LeaveManagementSystem

# Compile specific file
javac -d . src/com/elms/model/Employee.java

# List compiled classes
ls -la src/com/elms/
```

## Next Steps

1. ✅ Complete setup steps above
2. ✅ Test with sample data
3. 📚 Review code structure in README.md
4. 🔧 Customize for your needs
5. 🚀 Extend with additional features

Good luck! 🎉
