package com.elms.dao;

import com.elms.model.LeaveRequest;
import com.elms.util.DBConnection;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * LeaveRequestDAO - Data Access Object for LeaveRequest entity
 * Implements CRUD operations using SQL for leave request database interactions
 * DAO Pattern provides abstraction over database operations
 */
public class LeaveRequestDAO {

    /**
     * Create a new leave request in the database
     * @param leaveRequest LeaveRequest object to be inserted
     * @return true if insertion successful, false otherwise
     */
    public boolean addLeaveRequest(LeaveRequest leaveRequest) {
        String sql = "INSERT INTO leave_request (emp_id, start_date, end_date, leave_type, reason, status, request_date, approver_comments) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, leaveRequest.getEmpId());
            pstmt.setDate(2, Date.valueOf(leaveRequest.getStartDate()));
            pstmt.setDate(3, Date.valueOf(leaveRequest.getEndDate()));
            pstmt.setString(4, leaveRequest.getLeaveType());
            pstmt.setString(5, leaveRequest.getReason());
            pstmt.setString(6, leaveRequest.getStatus());
            pstmt.setDate(7, Date.valueOf(leaveRequest.getRequestDate()));
            pstmt.setString(8, leaveRequest.getApproverComments());
            
            int rowsInserted = pstmt.executeUpdate();
            return rowsInserted > 0;
        } catch (SQLException e) {
            System.out.println("Error adding leave request: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Retrieve a leave request by request ID
     * @param requestId Request ID
     * @return LeaveRequest object if found, null otherwise
     */
    public LeaveRequest getLeaveRequestById(int requestId) {
        String sql = "SELECT * FROM leave_request WHERE request_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, requestId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToLeaveRequest(rs);
            }
        } catch (SQLException e) {
            System.out.println("Error retrieving leave request: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Retrieve all leave requests for a specific employee
     * @param empId Employee ID
     * @return List of LeaveRequest objects for the employee
     */
    public List<LeaveRequest> getLeaveRequestsByEmpId(int empId) {
        List<LeaveRequest> leaveRequests = new ArrayList<>();
        String sql = "SELECT * FROM leave_request WHERE emp_id = ? ORDER BY request_date DESC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, empId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                leaveRequests.add(mapResultSetToLeaveRequest(rs));
            }
        } catch (SQLException e) {
            System.out.println("Error retrieving leave requests: " + e.getMessage());
            e.printStackTrace();
        }
        return leaveRequests;
    }

    /**
     * Retrieve all pending leave requests (for approval)
     * @return List of pending LeaveRequest objects
     */
    public List<LeaveRequest> getPendingLeaveRequests() {
        List<LeaveRequest> leaveRequests = new ArrayList<>();
        String sql = "SELECT * FROM leave_request WHERE status = 'PENDING' ORDER BY request_date ASC";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                leaveRequests.add(mapResultSetToLeaveRequest(rs));
            }
        } catch (SQLException e) {
            System.out.println("Error retrieving pending leave requests: " + e.getMessage());
            e.printStackTrace();
        }
        return leaveRequests;
    }

    /**
     * Retrieve all leave requests (for admin)
     * @return List of all LeaveRequest objects
     */
    public List<LeaveRequest> getAllLeaveRequests() {
        List<LeaveRequest> leaveRequests = new ArrayList<>();
        String sql = "SELECT * FROM leave_request ORDER BY request_date DESC";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                leaveRequests.add(mapResultSetToLeaveRequest(rs));
            }
        } catch (SQLException e) {
            System.out.println("Error retrieving all leave requests: " + e.getMessage());
            e.printStackTrace();
        }
        return leaveRequests;
    }

    /**
     * Update leave request status (Approve or Reject)
     * @param requestId Request ID
     * @param status New status (APPROVED or REJECTED)
     * @param approverComments Comments from approver
     * @return true if update successful, false otherwise
     */
    public boolean updateLeaveRequestStatus(int requestId, String status, String approverComments) {
        String sql = "UPDATE leave_request SET status = ?, approver_comments = ? WHERE request_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, status);
            pstmt.setString(2, approverComments);
            pstmt.setInt(3, requestId);
            
            int rowsUpdated = pstmt.executeUpdate();
            return rowsUpdated > 0;
        } catch (SQLException e) {
            System.out.println("Error updating leave request status: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Delete a leave request
     * @param requestId Request ID to delete
     * @return true if deletion successful, false otherwise
     */
    public boolean deleteLeaveRequest(int requestId) {
        String sql = "DELETE FROM leave_request WHERE request_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, requestId);
            int rowsDeleted = pstmt.executeUpdate();
            return rowsDeleted > 0;
        } catch (SQLException e) {
            System.out.println("Error deleting leave request: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Helper method to map ResultSet to LeaveRequest object
     * @param rs ResultSet from database query
     * @return LeaveRequest object
     * @throws SQLException
     */
    private LeaveRequest mapResultSetToLeaveRequest(ResultSet rs) throws SQLException {
        LeaveRequest leaveRequest = new LeaveRequest();
        leaveRequest.setRequestId(rs.getInt("request_id"));
        leaveRequest.setEmpId(rs.getInt("emp_id"));
        leaveRequest.setStartDate(rs.getDate("start_date").toLocalDate());
        leaveRequest.setEndDate(rs.getDate("end_date").toLocalDate());
        leaveRequest.setLeaveType(rs.getString("leave_type"));
        leaveRequest.setReason(rs.getString("reason"));
        leaveRequest.setStatus(rs.getString("status"));
        leaveRequest.setRequestDate(rs.getDate("request_date").toLocalDate());
        leaveRequest.setApproverComments(rs.getString("approver_comments"));
        return leaveRequest;
    }
}
