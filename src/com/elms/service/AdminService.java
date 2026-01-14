package com.elms.service;

import com.elms.dao.AdminDAO;
import com.elms.dao.EmployeeDAO;
import com.elms.dao.LeaveRequestDAO;
import com.elms.model.Admin;
import com.elms.model.Employee;
import com.elms.model.LeaveRequest;
import java.util.List;

/**
 * AdminService - Business logic for admin operations
 * Provides abstraction over DAO layer for admin-related operations
 * Handles leave request approvals and employee management
 */
public class AdminService {
    
    private AdminDAO adminDAO;
    private LeaveRequestDAO leaveRequestDAO;
    private EmployeeDAO employeeDAO;

    public AdminService() {
        this.adminDAO = new AdminDAO();
        this.leaveRequestDAO = new LeaveRequestDAO();
        this.employeeDAO = new EmployeeDAO();
    }

    /**
     * Admin login authentication
     * @param adminId Admin ID
     * @param password Admin password
     * @return Admin object if login successful, null otherwise
     */
    public Admin adminLogin(int adminId, String password) {
        if (password == null || password.isEmpty()) {
            System.out.println("Password cannot be empty!");
            return null;
        }
        return adminDAO.verifyLogin(adminId, password);
    }

    /**
     * Get all pending leave requests for approval
     * @return List of pending leave requests
     */
    public List<LeaveRequest> getPendingLeaveRequests() {
        return leaveRequestDAO.getPendingLeaveRequests();
    }

    /**
     * Get all leave requests
     * @return List of all leave requests
     */
    public List<LeaveRequest> getAllLeaveRequests() {
        return leaveRequestDAO.getAllLeaveRequests();
    }

    /**
     * Approve a leave request
     * @param requestId Leave request ID
     * @param approverComments Comments from approver
     * @return true if approval successful, false otherwise
     */
    public boolean approveLeaveRequest(int requestId, String approverComments) {
        LeaveRequest leaveRequest = leaveRequestDAO.getLeaveRequestById(requestId);
        
        if (leaveRequest == null) {
            System.out.println("Leave request not found!");
            return false;
        }

        if (!leaveRequest.getStatus().equals("PENDING")) {
            System.out.println("Request is already " + leaveRequest.getStatus() + "!");
            return false;
        }

        // Update leave request status to APPROVED
        if (!leaveRequestDAO.updateLeaveRequestStatus(requestId, "APPROVED", approverComments)) {
            System.out.println("Failed to update leave request status!");
            return false;
        }

        // Deduct leave balance from employee
        Employee employee = employeeDAO.getEmployeeById(leaveRequest.getEmpId());
        if (employee != null) {
            int daysRequested = leaveRequest.getDaysRequested();
            int newBalance = employee.getLeaveBalance() - daysRequested;
            employeeDAO.updateLeaveBalance(leaveRequest.getEmpId(), newBalance);
            System.out.println("Leave balance updated for employee " + leaveRequest.getEmpId() + ". New balance: " + newBalance);
        }

        return true;
    }

    /**
     * Reject a leave request
     * @param requestId Leave request ID
     * @param rejectionReason Reason for rejection
     * @return true if rejection successful, false otherwise
     */
    public boolean rejectLeaveRequest(int requestId, String rejectionReason) {
        LeaveRequest leaveRequest = leaveRequestDAO.getLeaveRequestById(requestId);
        
        if (leaveRequest == null) {
            System.out.println("Leave request not found!");
            return false;
        }

        if (!leaveRequest.getStatus().equals("PENDING")) {
            System.out.println("Request is already " + leaveRequest.getStatus() + "!");
            return false;
        }

        return leaveRequestDAO.updateLeaveRequestStatus(requestId, "REJECTED", rejectionReason);
    }

    /**
     * Get details of a specific leave request
     * @param requestId Request ID
     * @return LeaveRequest object
     */
    public LeaveRequest getLeaveRequestDetails(int requestId) {
        return leaveRequestDAO.getLeaveRequestById(requestId);
    }

    /**
     * Get leave requests for a specific employee
     * @param empId Employee ID
     * @return List of leave requests for the employee
     */
    public List<LeaveRequest> getEmployeeLeaveRequests(int empId) {
        return leaveRequestDAO.getLeaveRequestsByEmpId(empId);
    }

    /**
     * Get all employees
     * @return List of all employees
     */
    public List<Employee> getAllEmployees() {
        return employeeDAO.getAllEmployees();
    }

    /**
     * Get employee details
     * @param empId Employee ID
     * @return Employee object
     */
    public Employee getEmployeeDetails(int empId) {
        return employeeDAO.getEmployeeById(empId);
    }

    /**
     * Manually set employee leave balance
     * @param empId Employee ID
     * @param newBalance New leave balance
     * @return true if update successful, false otherwise
     */
    public boolean setLeaveBalance(int empId, int newBalance) {
        if (newBalance < 0) {
            System.out.println("Leave balance cannot be negative!");
            return false;
        }
        return employeeDAO.updateLeaveBalance(empId, newBalance);
    }
}
