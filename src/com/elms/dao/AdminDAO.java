package com.elms.dao;

import com.elms.model.Admin;
import com.elms.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * AdminDAO - Data Access Object for Admin entity
 * Implements CRUD operations for admin/manager accounts
 * DAO Pattern provides abstraction over database operations
 */
public class AdminDAO {

    /**
     * Verify admin login credentials
     * @param adminId Admin ID
     * @param password Admin password
     * @return Admin object if credentials are valid, null otherwise
     */
    public Admin verifyLogin(int adminId, String password) {
        String sql = "SELECT * FROM admin WHERE admin_id = ? AND password = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, adminId);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                Admin admin = new Admin();
                admin.setAdminId(rs.getInt("admin_id"));
                admin.setAdminName(rs.getString("admin_name"));
                admin.setEmail(rs.getString("email"));
                admin.setDepartment(rs.getString("department"));
                admin.setPassword(rs.getString("password"));
                return admin;
            }
        } catch (SQLException e) {
            System.out.println("Error verifying admin login: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Retrieve an admin by ID
     * @param adminId Admin ID
     * @return Admin object if found, null otherwise
     */
    public Admin getAdminById(int adminId) {
        String sql = "SELECT * FROM admin WHERE admin_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, adminId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                Admin admin = new Admin();
                admin.setAdminId(rs.getInt("admin_id"));
                admin.setAdminName(rs.getString("admin_name"));
                admin.setEmail(rs.getString("email"));
                admin.setDepartment(rs.getString("department"));
                admin.setPassword(rs.getString("password"));
                return admin;
            }
        } catch (SQLException e) {
            System.out.println("Error retrieving admin: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Add a new admin
     * @param admin Admin object to be inserted
     * @return true if insertion successful, false otherwise
     */
    public boolean addAdmin(Admin admin) {
        String sql = "INSERT INTO admin (admin_id, admin_name, email, department, password) " +
                     "VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, admin.getAdminId());
            pstmt.setString(2, admin.getAdminName());
            pstmt.setString(3, admin.getEmail());
            pstmt.setString(4, admin.getDepartment());
            pstmt.setString(5, admin.getPassword());
            
            int rowsInserted = pstmt.executeUpdate();
            return rowsInserted > 0;
        } catch (SQLException e) {
            System.out.println("Error adding admin: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Retrieve all admins
     * @return List of all Admin objects
     */
    public List<Admin> getAllAdmins() {
        List<Admin> admins = new ArrayList<>();
        String sql = "SELECT * FROM admin";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Admin admin = new Admin();
                admin.setAdminId(rs.getInt("admin_id"));
                admin.setAdminName(rs.getString("admin_name"));
                admin.setEmail(rs.getString("email"));
                admin.setDepartment(rs.getString("department"));
                admin.setPassword(rs.getString("password"));
                admins.add(admin);
            }
        } catch (SQLException e) {
            System.out.println("Error retrieving all admins: " + e.getMessage());
            e.printStackTrace();
        }
        return admins;
    }
}
