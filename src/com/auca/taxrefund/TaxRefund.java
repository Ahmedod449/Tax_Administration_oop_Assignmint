package com.auca.taxrefund;

import com.auca.abstracts.RegisteredTaxpayer;
import com.auca.exceptions.ValidationException;
import com.auca.interfaces.Identifiable;
import com.auca.interfaces.Validatable;
import com.auca.taxassessment.TaxAssessment;
import java.math.BigDecimal;
import java.time.LocalDate;

public class TaxRefund implements Identifiable, Validatable {
    private String refundId;
    private RegisteredTaxpayer taxpayer;
    private TaxAssessment assessment;
    private BigDecimal requestedAmount;
    private LocalDate requestDate;
    private String status;

    public TaxRefund(String refundId, RegisteredTaxpayer taxpayer, TaxAssessment assessment,
                     BigDecimal requestedAmount, LocalDate requestDate, String status) {
        this.refundId = refundId;
        this.taxpayer = taxpayer;
        this.assessment = assessment;
        this.requestedAmount = requestedAmount;
        this.requestDate = requestDate;
        this.status = status;
    }

    @Override
    public String getId() { return refundId; }

    @Override
    public String getDisplayName() { return "Refund " + refundId + " [" + status + "]"; }

    @Override
    public boolean isActive() {
        return "PENDING".equalsIgnoreCase(status) || "APPROVED".equalsIgnoreCase(status);
    }

    @Override
    public void validate() throws ValidationException {
        if (refundId == null || refundId.trim().length() < 3) {
            throw new ValidationException("Refund ID is required.");
        }
        if (taxpayer == null) {
            throw new ValidationException("Refund requires a registered taxpayer.");
        }
        if (assessment == null) {
            throw new ValidationException("Refund requires a supporting assessment.");
        }
        if (requestedAmount == null || requestedAmount.compareTo(BigDecimal.ZERO) <= 0
                || requestedAmount.scale() > 2
                || requestedAmount.compareTo(new BigDecimal("999999999999.99")) > 0) {
            throw new ValidationException("Requested amount must be > 0, <= 999999999999.99, and max 2 decimals.");
        }
        if (requestDate == null || requestDate.isAfter(LocalDate.now())) {
            throw new ValidationException("Request date cannot be in the future.");
        }
        if (status == null ||
                (!status.equals("PENDING") && !status.equals("APPROVED") && !status.equals("REJECTED") && !status.equals("CANCELLED"))) {
            throw new ValidationException("Invalid refund status.");
        }
    }

    @Override
    public String getSummary() {
        return getDisplayName() + " | Amount: " + requestedAmount + " | Date: " + requestDate;
    }

    @Override
    public void printDetails() {
        System.out.println(getSummary());
    }

    public String getRefundId() { return refundId; }
    public void setRefundId(String refundId) { this.refundId = refundId; }
    public RegisteredTaxpayer getTaxpayer() { return taxpayer; }
    public void setTaxpayer(RegisteredTaxpayer taxpayer) { this.taxpayer = taxpayer; }
    public TaxAssessment getAssessment() { return assessment; }
    public void setAssessment(TaxAssessment assessment) { this.assessment = assessment; }
    public BigDecimal getRequestedAmount() { return requestedAmount; }
    public void setRequestedAmount(BigDecimal requestedAmount) { this.requestedAmount = requestedAmount; }
    public LocalDate getRequestDate() { return requestDate; }
    public void setRequestDate(LocalDate requestDate) { this.requestDate = requestDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}