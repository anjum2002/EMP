package com.elms;

import com.elms.model.Admin;
import com.elms.model.Employee;
import com.elms.model.LeaveRequest;
import com.elms.service.AdminService;
import com.elms.service.EmployeeService;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

/**
 * Main Application Class - Employee Leave Management System
 * Provides console-based UI for employees and admins
 * Demonstrates OOP principles, DAO pattern, and CRUD operations
 */
public class LeaveManagementSystem {
    
    private static Scanner scanner = new Scanner(System.in);
    private static EmployeeService employeeService = new EmployeeService();
    private static AdminService adminService = new AdminService();
    private static DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static Employee currentEmployee = null;
    private static Admin currentAdmin = null;

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("Employee Leave Management System");
        System.out.println("========================================\n");

        boolean running = true;
        while (running) {
            displayMainMenu();
            int choice = getIntInput();

            switch (choice) {
                case 1:
                    employeeMenu();
                    break;
                case 2:
                    adminMenu();
                    break;
                case 3:
                    running = false;
                    System.out.println("Thank you for using the system. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.\n");
            }
        }
        scanner.close();
    }

    private static void displayMainMenu() {
        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. Employee Login");
        System.out.println("2. Admin Login");
        System.out.println("3. Exit");
        System.out.print("Enter your choice: ");
    }

    /**
     * Employee menu with leave request and profile options
     */
    private static void employeeMenu() {
        System.out.print("\nEnter Employee ID: ");
        int empId = getIntInput();
        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        currentEmployee = employeeService.employeeLogin(empId, password);
        
        if (currentEmployee == null) {
            System.out.println("Invalid Employee ID or Password!");
            return;
        }

        System.out.println("\nWelcome, " + currentEmployee.getEmpName() + "!");

        boolean employeeLoggedIn = true;
        while (employeeLoggedIn) {
            displayEmployeeMenu();
            int choice = getIntInput();

            switch (choice) {
                case 1:
                    submitLeaveRequest();
                    break;
                case 2:
                    viewMyLeaveRequests();
                    break;
                case 3:
                    viewLeaveBalance();
                    break;
                case 4:
                    viewProfile();
                    break;
                case 5:
                    employeeLoggedIn = false;
                    System.out.println("Logged out successfully!\n");
                    currentEmployee = null;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.\n");
            }
        }
    }

    private static void displayEmployeeMenu() {
        System.out.println("\n========== EMPLOYEE MENU ==========");
        System.out.println("1. Submit Leave Request");
        System.out.println("2. View My Leave Requests");
        System.out.println("3. View Leave Balance");
        System.out.println("4. View Profile");
        System.out.println("5. Logout");
        System.out.print("Enter your choice: ");
    }

    /**
     * Submit a new leave request
     */
    private static void submitLeaveRequest() {
        System.out.println("\n========== SUBMIT LEAVE REQUEST ==========");
        
        System.out.print("Enter start date (yyyy-MM-dd): ");
        String startDateStr = scanner.nextLine();
        System.out.print("Enter end date (yyyy-MM-dd): ");
        String endDateStr = scanner.nextLine();

        try {
            LocalDate startDate = LocalDate.parse(startDateStr, dateFormatter);
            LocalDate endDate = LocalDate.parse(endDateStr, dateFormatter);

            System.out.print("Enter leave type (e.g., Sick Leave, Casual Leave, Annual Leave): ");
            String leaveType = scanner.nextLine();

            System.out.print("Enter reason for leave: ");
            String reason = scanner.nextLine();

            if (employeeService.submitLeaveRequest(currentEmployee.getEmpId(), startDate, endDate, leaveType, reason)) {
                System.out.println("Leave request submitted successfully!");
            } else {
                System.out.println("Failed to submit leave request. Please check your leave balance.");
            }
        } catch (Exception e) {
            System.out.println("Invalid date format or input! Please use yyyy-MM-dd format.");
        }
    }

    /**
     * View all leave requests submitted by the current employee
     */
    private static void viewMyLeaveRequests() {
        System.out.println("\n========== MY LEAVE REQUESTS ==========");
        List<LeaveRequest> requests = employeeService.getMyLeaveRequests(currentEmployee.getEmpId());

        if (requests.isEmpty()) {
            System.out.println("You have no leave requests.");
            return;
        }

        for (LeaveRequest request : requests) {
            displayLeaveRequestDetails(request);
        }
    }

    /**
     * View current leave balance
     */
    private static void viewLeaveBalance() {
        System.out.println("\n========== LEAVE BALANCE ==========");
        int balance = employeeService.getLeaveBalance(currentEmployee.getEmpId());
        System.out.println("Your current leave balance: " + balance + " days");
    }

    /**
     * View employee profile
     */
    private static void viewProfile() {
        System.out.println("\n========== MY PROFILE ==========");
        System.out.println(currentEmployee);
    }

    /**
     * Admin menu for approving/rejecting leave requests and managing employees
     */
    private static void adminMenu() {
        System.out.print("\nEnter Admin ID: ");
        int adminId = getIntInput();
        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        currentAdmin = adminService.adminLogin(adminId, password);
        
        if (currentAdmin == null) {
            System.out.println("Invalid Admin ID or Password!");
            return;
        }

        System.out.println("\nWelcome, " + currentAdmin.getAdminName() + "!");

        boolean adminLoggedIn = true;
        while (adminLoggedIn) {
            displayAdminMenu();
            int choice = getIntInput();

            switch (choice) {
                case 1:
                    viewPendingRequests();
                    break;
                case 2:
                    approveLeaveRequest();
                    break;
                case 3:
                    rejectLeaveRequest();
                    break;
                case 4:
                    viewAllLeaveRequests();
                    break;
                case 5:
                    viewAllEmployees();
                    break;
                case 6:
                    setEmployeeLeaveBalance();
                    break;
                case 7:
                    adminLoggedIn = false;
                    System.out.println("Logged out successfully!\n");
                    currentAdmin = null;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.\n");
            }
        }
    }

    private static void displayAdminMenu() {
        System.out.println("\n========== ADMIN MENU ==========");
        System.out.println("1. View Pending Leave Requests");
        System.out.println("2. Approve Leave Request");
        System.out.println("3. Reject Leave Request");
        System.out.println("4. View All Leave Requests");
        System.out.println("5. View All Employees");
        System.out.println("6. Set Employee Leave Balance");
        System.out.println("7. Logout");
        System.out.print("Enter your choice: ");
    }

    /**
     * View all pending leave requests
     */
    private static void viewPendingRequests() {
        System.out.println("\n========== PENDING LEAVE REQUESTS ==========");
        List<LeaveRequest> pendingRequests = adminService.getPendingLeaveRequests();

        if (pendingRequests.isEmpty()) {
            System.out.println("No pending leave requests.");
            return;
        }

        for (LeaveRequest request : pendingRequests) {
            displayLeaveRequestDetails(request);
            System.out.println("---");
        }
    }

    /**
     * Approve a leave request
     */
    private static void approveLeaveRequest() {
        System.out.println("\n========== APPROVE LEAVE REQUEST ==========");
        System.out.print("Enter Request ID: ");
        int requestId = getIntInput();

        LeaveRequest request = adminService.getLeaveRequestDetails(requestId);
        if (request == null) {
            System.out.println("Leave request not found!");
            return;
        }

        displayLeaveRequestDetails(request);
        System.out.print("Enter approval comments: ");
        String comments = scanner.nextLine();

        if (adminService.approveLeaveRequest(requestId, comments)) {
            System.out.println("Leave request approved successfully!");
        } else {
            System.out.println("Failed to approve leave request.");
        }
    }

    /**
     * Reject a leave request
     */
    private static void rejectLeaveRequest() {
        System.out.println("\n========== REJECT LEAVE REQUEST ==========");
        System.out.print("Enter Request ID: ");
        int requestId = getIntInput();

        LeaveRequest request = adminService.getLeaveRequestDetails(requestId);
        if (request == null) {
            System.out.println("Leave request not found!");
            return;
        }

        displayLeaveRequestDetails(request);
        System.out.print("Enter rejection reason: ");
        String reason = scanner.nextLine();

        if (adminService.rejectLeaveRequest(requestId, reason)) {
            System.out.println("Leave request rejected successfully!");
        } else {
            System.out.println("Failed to reject leave request.");
        }
    }

    /**
     * View all leave requests
     */
    private static void viewAllLeaveRequests() {
        System.out.println("\n========== ALL LEAVE REQUESTS ==========");
        List<LeaveRequest> allRequests = adminService.getAllLeaveRequests();

        if (allRequests.isEmpty()) {
            System.out.println("No leave requests found.");
            return;
        }

        for (LeaveRequest request : allRequests) {
            displayLeaveRequestDetails(request);
            System.out.println("---");
        }
    }

    /**
     * View all employees
     */
    private static void viewAllEmployees() {
        System.out.println("\n========== ALL EMPLOYEES ==========");
        List<Employee> employees = adminService.getAllEmployees();

        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }

        for (Employee emp : employees) {
            System.out.println(emp);
            System.out.println("---");
        }
    }

    /**
     * Set leave balance for an employee
     */
    private static void setEmployeeLeaveBalance() {
        System.out.println("\n========== SET EMPLOYEE LEAVE BALANCE ==========");
        System.out.print("Enter Employee ID: ");
        int empId = getIntInput();
        System.out.print("Enter new leave balance: ");
        int newBalance = getIntInput();

        if (adminService.setLeaveBalance(empId, newBalance)) {
            System.out.println("Leave balance updated successfully!");
        } else {
            System.out.println("Failed to update leave balance.");
        }
    }

    /**
     * Display leave request details
     */
    private static void displayLeaveRequestDetails(LeaveRequest request) {
        System.out.println("Request ID: " + request.getRequestId());
        System.out.println("Employee ID: " + request.getEmpId());
        System.out.println("Start Date: " + request.getStartDate());
        System.out.println("End Date: " + request.getEndDate());
        System.out.println("Days Requested: " + request.getDaysRequested());
        System.out.println("Leave Type: " + request.getLeaveType());
        System.out.println("Reason: " + request.getReason());
        System.out.println("Status: " + request.getStatus());
        System.out.println("Request Date: " + request.getRequestDate());
        if (request.getApproverComments() != null) {
            System.out.println("Approver Comments: " + request.getApproverComments());
        }
    }

    /**
     * Get integer input from user
     */
    private static int getIntInput() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Please enter a valid number.");
            return -1;
        }
    }
}
