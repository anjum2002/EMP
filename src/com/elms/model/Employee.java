package com.elms.model;

/**
 * Employee Model class - Represents an employee in the system
 * Encapsulates employee data with private attributes and public getters/setters
 */
public class Employee {
    private int empId;
    private String empName;
    private String email;
    private String department;
    private double salary;
    private String password;
    private int leaveBalance;

    // Constructor
    public Employee(int empId, String empName, String email, String department, 
                   double salary, String password, int leaveBalance) {
        this.empId = empId;
        this.empName = empName;
        this.email = email;
        this.department = department;
        this.salary = salary;
        this.password = password;
        this.leaveBalance = leaveBalance;
    }

    // Default constructor
    public Employee() {
    }

    // Getters and Setters (Encapsulation)
    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getLeaveBalance() {
        return leaveBalance;
    }

    public void setLeaveBalance(int leaveBalance) {
        this.leaveBalance = leaveBalance;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "empId=" + empId +
                ", empName='" + empName + '\'' +
                ", email='" + email + '\'' +
                ", department='" + department + '\'' +
                ", salary=" + salary +
                ", leaveBalance=" + leaveBalance +
                '}';
    }
}
