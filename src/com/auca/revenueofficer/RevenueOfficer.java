package com.auca.revenueofficer;

import com.auca.abstracts.TaxParty;
import com.auca.exceptions.ValidationException;
import java.math.BigDecimal;
import java.time.LocalDate;

public class RevenueOfficer extends TaxParty {
    private String staffNumber;
    private String department;
    private String role;
    private LocalDate hireDate;
    private BigDecimal approvalLimit;
    private boolean active;

    public RevenueOfficer(String partyId, String firstName, String lastName,
                          String email, String phoneNumber, LocalDate dateOfBirth,
                          String staffNumber, String department, String role,
                          LocalDate hireDate, BigDecimal approvalLimit, boolean active) {
        super(partyId, firstName, lastName, email, phoneNumber, dateOfBirth);
        this.staffNumber = staffNumber;
        this.department = department;
        this.role = role;
        this.hireDate = hireDate;
        this.approvalLimit = approvalLimit;
        this.active = active;
    }

    @Override
    public boolean isActive() {
        return active;
    }

    @Override
    public void validate() throws ValidationException {
        super.validate();
        if (staffNumber == null || staffNumber.trim().length() < 3) {
            throw new ValidationException("Staff number is required.");
        }
        if (department == null || department.trim().length() < 2) {
            throw new ValidationException("Department is required.");
        }
        if (role == null || role.trim().length() < 2) {
            throw new ValidationException("Role is required.");
        }
        if (hireDate == null || hireDate.isAfter(LocalDate.now())) {
            throw new ValidationException("Hire date cannot be in the future.");
        }
        if (approvalLimit == null || approvalLimit.compareTo(BigDecimal.ZERO) < 0
                || approvalLimit.scale() > 2
                || approvalLimit.compareTo(new BigDecimal("999999999999.99")) > 0) {
            throw new ValidationException("Approval limit must be >= 0, <= 999999999999.99, and max 2 decimals.");
        }
    }

    @Override
    public String getDisplayName() {
        return getFirstName() + " " + getLastName() + " [Officer: " + staffNumber + "]";
    }

    @Override
    public String getSummary() {
        return super.getSummary() + " | Staff: " + staffNumber + " | Dept: " + department
                + " | Limit: " + approvalLimit + " | Active: " + (active ? "YES" : "NO");
    }

    @Override
    public void printDetails() {
        System.out.println(getSummary() + " | Role: " + role + " | Hired: " + hireDate);
    }

    public String getStaffNumber() { return staffNumber; }
    public void setStaffNumber(String staffNumber) { this.staffNumber = staffNumber; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public LocalDate getHireDate() { return hireDate; }
    public void setHireDate(LocalDate hireDate) { this.hireDate = hireDate; }
    public BigDecimal getApprovalLimit() { return approvalLimit; }
    public void setApprovalLimit(BigDecimal approvalLimit) { this.approvalLimit = approvalLimit; }
    public boolean isOfficerActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
