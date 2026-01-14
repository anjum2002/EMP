package com.elms.service;

import com.elms.dao.EmployeeDAO;
import com.elms.dao.LeaveRequestDAO;
import com.elms.model.Employee;
import com.elms.model.LeaveRequest;
import java.time.LocalDate;
import java.util.List;

/**
 * EmployeeService - Business logic for employee operations
 * Provides abstraction over DAO layer for employee-related operations
 * Implements encapsulation and separation of concerns
 */
public class EmployeeService {
    
    private EmployeeDAO employeeDAO;
    private LeaveRequestDAO leaveRequestDAO;
    
    public EmployeeService() {
        this.employeeDAO = new EmployeeDAO();
        this.leaveRequestDAO = new LeaveRequestDAO();
    }

    /**
     * Register a new employee
     * @param employee Employee details
     * @return true if registration successful, false otherwise
     */
    public boolean registerEmployee(Employee employee) {
        if (employee == null || employee.getEmpName() == null || employee.getEmail() == null) {
            System.out.println("Invalid employee data!");
            return false;
        }
        return employeeDAO.addEmployee(employee);
    }

    /**
     * Employee login authentication
     * @param empId Employee ID
     * @param password Employee password
     * @return Employee object if login successful, null otherwise
     */
    public Employee employeeLogin(int empId, String password) {
        if (password == null || password.isEmpty()) {
            System.out.println("Password cannot be empty!");
            return null;
        }
        return employeeDAO.verifyLogin(empId, password);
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
     * Update employee information
     * @param employee Updated employee details
     * @return true if update successful, false otherwise
     */
    public boolean updateEmployeeInfo(Employee employee) {
        if (employee == null || employee.getEmpId() <= 0) {
            System.out.println("Invalid employee data!");
            return false;
        }
        return employeeDAO.updateEmployee(employee);
    }

    /**
     * Submit a leave request
     * @param empId Employee ID
     * @param startDate Leave start date
     * @param endDate Leave end date
     * @param leaveType Type of leave
     * @param reason Reason for leave
     * @return true if request submitted successfully, false otherwise
     */
    public boolean submitLeaveRequest(int empId, LocalDate startDate, LocalDate endDate, 
                                      String leaveType, String reason) {
        // Validate dates
        if (startDate == null || endDate == null || startDate.isAfter(endDate)) {
            System.out.println("Invalid dates! Start date should be before or equal to end date.");
            return false;
        }

        // Get employee to check leave balance
        Employee employee = employeeDAO.getEmployeeById(empId);
        if (employee == null) {
            System.out.println("Employee not found!");
            return false;
        }

        // Calculate days requested
        int daysRequested = (int) java.time.temporal.ChronoUnit.DAYS.between(startDate, endDate) + 1;

        // Check if employee has enough leave balance
        if (employee.getLeaveBalance() < daysRequested) {
            System.out.println("Insufficient leave balance! Available: " + employee.getLeaveBalance() + ", Requested: " + daysRequested);
            return false;
        }

        // Create leave request
        LeaveRequest leaveRequest = new LeaveRequest();
        leaveRequest.setEmpId(empId);
        leaveRequest.setStartDate(startDate);
        leaveRequest.setEndDate(endDate);
        leaveRequest.setLeaveType(leaveType);
        leaveRequest.setReason(reason);
        leaveRequest.setStatus("PENDING");
        leaveRequest.setRequestDate(LocalDate.now());

        return leaveRequestDAO.addLeaveRequest(leaveRequest);
    }

    /**
     * Get all leave requests for an employee
     * @param empId Employee ID
     * @return List of leave requests
     */
    public List<LeaveRequest> getMyLeaveRequests(int empId) {
        return leaveRequestDAO.getLeaveRequestsByEmpId(empId);
    }

    /**
     * Cancel a leave request (if still pending)
     * @param requestId Request ID
     * @return true if cancellation successful, false otherwise
     */
    public boolean cancelLeaveRequest(int requestId) {
        LeaveRequest leaveRequest = leaveRequestDAO.getLeaveRequestById(requestId);
        
        if (leaveRequest == null) {
            System.out.println("Leave request not found!");
            return false;
        }

        if (!leaveRequest.getStatus().equals("PENDING")) {
            System.out.println("Cannot cancel a " + leaveRequest.getStatus() + " request!");
            return false;
        }

        return leaveRequestDAO.deleteLeaveRequest(requestId);
    }

    /**
     * Get leave balance for an employee
     * @param empId Employee ID
     * @return Leave balance
     */
    public int getLeaveBalance(int empId) {
        Employee employee = employeeDAO.getEmployeeById(empId);
        if (employee != null) {
            return employee.getLeaveBalance();
        }
        return -1;
    }
}
