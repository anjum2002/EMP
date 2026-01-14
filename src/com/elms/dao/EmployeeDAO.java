package com.elms.dao;

import com.elms.model.Employee;
import com.elms.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * EmployeeDAO - Data Access Object for Employee entity
 * Implements CRUD operations using SQL for database interactions
 * DAO Pattern provides abstraction over database operations
 */
public class EmployeeDAO {

    /**
     * Create a new employee record in the database
     * @param employee Employee object to be inserted
     * @return true if insertion successful, false otherwise
     */
    public boolean addEmployee(Employee employee) {
        String sql = "INSERT INTO employee (emp_id, emp_name, email, department, salary, password, leave_balance) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, employee.getEmpId());
            pstmt.setString(2, employee.getEmpName());
            pstmt.setString(3, employee.getEmail());
            pstmt.setString(4, employee.getDepartment());
            pstmt.setDouble(5, employee.getSalary());
            pstmt.setString(6, employee.getPassword());
            pstmt.setInt(7, employee.getLeaveBalance());
            
            int rowsInserted = pstmt.executeUpdate();
            return rowsInserted > 0;
        } catch (SQLException e) {
            System.out.println("Error adding employee: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Retrieve an employee by ID
     * @param empId Employee ID
     * @return Employee object if found, null otherwise
     */
    public Employee getEmployeeById(int empId) {
        String sql = "SELECT * FROM employee WHERE emp_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, empId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                Employee employee = new Employee();
                employee.setEmpId(rs.getInt("emp_id"));
                employee.setEmpName(rs.getString("emp_name"));
                employee.setEmail(rs.getString("email"));
                employee.setDepartment(rs.getString("department"));
                employee.setSalary(rs.getDouble("salary"));
                employee.setPassword(rs.getString("password"));
                employee.setLeaveBalance(rs.getInt("leave_balance"));
                return employee;
            }
        } catch (SQLException e) {
            System.out.println("Error retrieving employee: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Retrieve all employees
     * @return List of all Employee objects
     */
    public List<Employee> getAllEmployees() {
        List<Employee> employees = new ArrayList<>();
        String sql = "SELECT * FROM employee";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Employee employee = new Employee();
                employee.setEmpId(rs.getInt("emp_id"));
                employee.setEmpName(rs.getString("emp_name"));
                employee.setEmail(rs.getString("email"));
                employee.setDepartment(rs.getString("department"));
                employee.setSalary(rs.getDouble("salary"));
                employee.setPassword(rs.getString("password"));
                employee.setLeaveBalance(rs.getInt("leave_balance"));
                employees.add(employee);
            }
        } catch (SQLException e) {
            System.out.println("Error retrieving all employees: " + e.getMessage());
            e.printStackTrace();
        }
        return employees;
    }

    /**
     * Update an employee record
     * @param employee Employee object with updated values
     * @return true if update successful, false otherwise
     */
    public boolean updateEmployee(Employee employee) {
        String sql = "UPDATE employee SET emp_name = ?, email = ?, department = ?, salary = ?, leave_balance = ? " +
                     "WHERE emp_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, employee.getEmpName());
            pstmt.setString(2, employee.getEmail());
            pstmt.setString(3, employee.getDepartment());
            pstmt.setDouble(4, employee.getSalary());
            pstmt.setInt(5, employee.getLeaveBalance());
            pstmt.setInt(6, employee.getEmpId());
            
            int rowsUpdated = pstmt.executeUpdate();
            return rowsUpdated > 0;
        } catch (SQLException e) {
            System.out.println("Error updating employee: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Delete an employee record
     * @param empId Employee ID to delete
     * @return true if deletion successful, false otherwise
     */
    public boolean deleteEmployee(int empId) {
        String sql = "DELETE FROM employee WHERE emp_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, empId);
            int rowsDeleted = pstmt.executeUpdate();
            return rowsDeleted > 0;
        } catch (SQLException e) {
            System.out.println("Error deleting employee: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Verify employee login credentials
     * @param empId Employee ID
     * @param password Employee password
     * @return Employee object if credentials are valid, null otherwise
     */
    public Employee verifyLogin(int empId, String password) {
        String sql = "SELECT * FROM employee WHERE emp_id = ? AND password = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, empId);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                Employee employee = new Employee();
                employee.setEmpId(rs.getInt("emp_id"));
                employee.setEmpName(rs.getString("emp_name"));
                employee.setEmail(rs.getString("email"));
                employee.setDepartment(rs.getString("department"));
                employee.setSalary(rs.getDouble("salary"));
                employee.setPassword(rs.getString("password"));
                employee.setLeaveBalance(rs.getInt("leave_balance"));
                return employee;
            }
        } catch (SQLException e) {
            System.out.println("Error verifying login: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Update employee leave balance
     * @param empId Employee ID
     * @param newBalance New leave balance
     * @return true if update successful, false otherwise
     */
    public boolean updateLeaveBalance(int empId, int newBalance) {
        String sql = "UPDATE employee SET leave_balance = ? WHERE emp_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, newBalance);
            pstmt.setInt(2, empId);
            int rowsUpdated = pstmt.executeUpdate();
            return rowsUpdated > 0;
        } catch (SQLException e) {
            System.out.println("Error updating leave balance: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}
