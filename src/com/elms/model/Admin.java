package com.elms.model;

/**
 * Admin Model class - Represents an admin/manager who approves leave requests
 * Encapsulates admin data with private attributes
 */
public class Admin {
    private int adminId;
    private String adminName;
    private String email;
    private String department;
    private String password;

    // Constructor
    public Admin(int adminId, String adminName, String email, String department, String password) {
        this.adminId = adminId;
        this.adminName = adminName;
        this.email = email;
        this.department = department;
        this.password = password;
    }

    // Default constructor
    public Admin() {
    }

    // Getters and Setters (Encapsulation)
    public int getAdminId() {
        return adminId;
    }

    public void setAdminId(int adminId) {
        this.adminId = adminId;
    }

    public String getAdminName() {
        return adminName;
    }

    public void setAdminName(String adminName) {
        this.adminName = adminName;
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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "Admin{" +
                "adminId=" + adminId +
                ", adminName='" + adminName + '\'' +
                ", email='" + email + '\'' +
                ", department='" + department + '\'' +
                '}';
    }
}
