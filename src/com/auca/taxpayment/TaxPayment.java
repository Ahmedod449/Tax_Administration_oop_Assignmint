package com.auca.taxpayment;

import com.auca.exceptions.ValidationException;
import com.auca.interfaces.Identifiable;
import com.auca.interfaces.Validatable;
import com.auca.taxassessment.TaxAssessment;
import java.math.BigDecimal;
import java.time.LocalDate;

public class TaxPayment implements Identifiable, Validatable {
    private String paymentId;
    private TaxAssessment assessment;
    private String paymentReference;
    private BigDecimal amount;
    private LocalDate paymentDate;
    private String paymentMethod;

    public TaxPayment(String paymentId, TaxAssessment assessment, String paymentReference,
                      BigDecimal amount, LocalDate paymentDate, String paymentMethod) {
        this.paymentId = paymentId;
        this.assessment = assessment;
        this.paymentReference = paymentReference;
        this.amount = amount;
        this.paymentDate = paymentDate;
        this.paymentMethod = paymentMethod;
    }

    @Override
    public String getId() { return paymentId; }

    @Override
    public String getDisplayName() { return "Payment " + paymentId + " (" + paymentReference + ")"; }

    @Override
    public boolean isActive() { return amount != null && amount.compareTo(BigDecimal.ZERO) > 0; }

    @Override
    public void validate() throws ValidationException {
        if (paymentId == null || paymentId.trim().length() < 3) {
            throw new ValidationException("Payment ID is required.");
        }
        if (assessment == null || !"CONFIRMED".equalsIgnoreCase(assessment.getStatus())) {
            throw new ValidationException("Payments require a CONFIRMED assessment.");
        }
        if (paymentReference == null || paymentReference.trim().length() < 3) {
            throw new ValidationException("Payment reference is required.");
        }
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0
                || amount.scale() > 2
                || amount.compareTo(new BigDecimal("999999999999.99")) > 0) {
            throw new ValidationException("Payment amount must be > 0, <= 999999999999.99, and max 2 decimals.");
        }
        if (paymentDate == null || paymentDate.isAfter(LocalDate.now())) {
            throw new ValidationException("Payment date cannot be in the future.");
        }
        if (paymentMethod == null || paymentMethod.trim().length() < 2) {
            throw new ValidationException("Payment method is required.");
        }
    }

    @Override
    public String getSummary() {
        return getDisplayName() + " | Amount: " + amount + " | Method: " + paymentMethod + " | Date: " + paymentDate;
    }

    @Override
    public void printDetails() {
        System.out.println(getSummary());
    }

    public String getPaymentId() { return paymentId; }
    public void setPaymentId(String paymentId) { this.paymentId = paymentId; }
    public TaxAssessment getAssessment() { return assessment; }
    public void setAssessment(TaxAssessment assessment) { this.assessment = assessment; }
    public String getPaymentReference() { return paymentReference; }
    public void setPaymentReference(String paymentReference) { this.paymentReference = paymentReference; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public LocalDate getPaymentDate() { return paymentDate; }
    public void setPaymentDate(LocalDate paymentDate) { this.paymentDate = paymentDate; }
    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
}
