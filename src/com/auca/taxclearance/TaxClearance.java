package com.auca.taxclearance;

import com.auca.abstracts.RegisteredTaxpayer;
import com.auca.exceptions.ValidationException;
import com.auca.interfaces.Identifiable;
import com.auca.interfaces.Validatable;
import com.auca.revenueofficer.RevenueOfficer;
import java.time.LocalDate;

public class TaxClearance implements Identifiable, Validatable {
    private String clearanceId;
    private RegisteredTaxpayer taxpayer;
    private LocalDate requestDate;
    private LocalDate expiryDate;
    private String status;
    private RevenueOfficer approvedBy;

    public TaxClearance(String clearanceId, RegisteredTaxpayer taxpayer, LocalDate requestDate,
                        LocalDate expiryDate, String status, RevenueOfficer approvedBy) {
        this.clearanceId = clearanceId;
        this.taxpayer = taxpayer;
        this.requestDate = requestDate;
        this.expiryDate = expiryDate;
        this.status = status;
        this.approvedBy = approvedBy;
    }

    @Override
    public String getId() { return clearanceId; }

    @Override
    public String getDisplayName() { return "Clearance " + clearanceId + " [" + status + "]"; }

    @Override
    public boolean isActive() {
        return "APPROVED".equalsIgnoreCase(status) && expiryDate != null && !expiryDate.isBefore(LocalDate.now());
    }

    @Override
    public void validate() throws ValidationException {
        if (clearanceId == null || clearanceId.trim().length() < 3) {
            throw new ValidationException("Clearance ID is required.");
        }
        if (taxpayer == null) {
            throw new ValidationException("Clearance requires a registered taxpayer.");
        }
        if (requestDate == null || requestDate.isAfter(LocalDate.now())) {
            throw new ValidationException("Request date cannot be in the future.");
        }
        if (expiryDate == null || !expiryDate.isAfter(requestDate)) {
            throw new ValidationException("Expiry date must be after request date.");
        }
        if (status == null || (!status.equals("APPROVED") && !status.equals("REJECTED") && !status.equals("PENDING"))) {
            throw new ValidationException("Invalid clearance status.");
        }
        if ("APPROVED".equals(status) && (approvedBy == null || !approvedBy.isActive())) {
            throw new ValidationException("Approved clearance requires an active revenue officer.");
        }
    }

    @Override
    public String getSummary() {
        String officer = approvedBy != null ? approvedBy.getDisplayName() : "None";
        return getDisplayName() + " | Req: " + requestDate + " | Exp: " + expiryDate + " | Officer: " + officer;
    }

    @Override
    public void printDetails() {
        System.out.println(getSummary());
    }

    public String getClearanceId() { return clearanceId; }
    public void setClearanceId(String clearanceId) { this.clearanceId = clearanceId; }
    public RegisteredTaxpayer getTaxpayer() { return taxpayer; }
    public void setTaxpayer(RegisteredTaxpayer taxpayer) { this.taxpayer = taxpayer; }
    public LocalDate getRequestDate() { return requestDate; }
    public void setRequestDate(LocalDate requestDate) { this.requestDate = requestDate; }
    public LocalDate getExpiryDate() { return expiryDate; }
    public void setExpiryDate(LocalDate expiryDate) { this.expiryDate = expiryDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public RevenueOfficer getApprovedBy() { return approvedBy; }
    public void setApprovedBy(RevenueOfficer approvedBy) { this.approvedBy = approvedBy; }
}