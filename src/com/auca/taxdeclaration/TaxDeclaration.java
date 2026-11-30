package com.auca.taxdeclaration;

import com.auca.exceptions.ValidationException;
import com.auca.interfaces.Identifiable;
import com.auca.interfaces.Validatable;
import com.auca.taxobligation.TaxObligation;
import java.math.BigDecimal;
import java.time.LocalDate;

public class TaxDeclaration implements Identifiable, Validatable {
    private String declarationId;
    private TaxObligation obligation;
    private LocalDate filingDate;
    private BigDecimal taxableAmount;
    private BigDecimal declaredTax;
    private String status;

    public TaxDeclaration(String declarationId, TaxObligation obligation, LocalDate filingDate,
                          BigDecimal taxableAmount, BigDecimal declaredTax, String status) {
        this.declarationId = declarationId;
        this.obligation = obligation;
        this.filingDate = filingDate;
        this.taxableAmount = taxableAmount;
        this.declaredTax = declaredTax;
        this.status = status;
    }

    @Override
    public String getId() { return declarationId; }

    @Override
    public String getDisplayName() {
        return "Declaration " + declarationId + " [" + status + "]";
    }

    @Override
    public boolean isActive() {
        return !"REJECTED".equalsIgnoreCase(status);
    }

    @Override
    public void validate() throws ValidationException {
        if (declarationId == null || declarationId.trim().length() < 3) {
            throw new ValidationException("Declaration ID is required.");
        }
        if (obligation == null) {
            throw new ValidationException("Declaration must reference a valid obligation.");
        }
        if (filingDate == null || filingDate.isAfter(LocalDate.now())) {
            throw new ValidationException("Filing date cannot be in the future.");
        }
        if (taxableAmount == null || taxableAmount.compareTo(BigDecimal.ZERO) < 0
                || taxableAmount.scale() > 2
                || taxableAmount.compareTo(new BigDecimal("999999999999.99")) > 0) {
            throw new ValidationException("Taxable amount must be >= 0, <= 999999999999.99, and max 2 decimals.");
        }
        if (declaredTax == null || declaredTax.compareTo(BigDecimal.ZERO) < 0
                || declaredTax.scale() > 2
                || declaredTax.compareTo(new BigDecimal("999999999999.99")) > 0) {
            throw new ValidationException("Declared tax must be >= 0, <= 999999999999.99, and max 2 decimals.");
        }
        if (status == null ||
                (!status.equals("SUBMITTED") && !status.equals("LATE") && !status.equals("ASSESSED") && !status.equals("REJECTED"))) {
            throw new ValidationException("Invalid declaration status.");
        }
    }

    @Override
    public String getSummary() {
        return getDisplayName() + " | Filed: " + filingDate + " | Taxable: " + taxableAmount
                + " | Declared: " + declaredTax;
    }

    @Override
    public void printDetails() {
        System.out.println(getSummary() + " | Obligation: " + (obligation != null ? obligation.getId() : "N/A"));
    }

    public String getDeclarationId() { return declarationId; }
    public void setDeclarationId(String declarationId) { this.declarationId = declarationId; }
    public TaxObligation getObligation() { return obligation; }
    public void setObligation(TaxObligation obligation) { this.obligation = obligation; }
    public LocalDate getFilingDate() { return filingDate; }
    public void setFilingDate(LocalDate filingDate) { this.filingDate = filingDate; }
    public BigDecimal getTaxableAmount() { return taxableAmount; }
    public void setTaxableAmount(BigDecimal taxableAmount) { this.taxableAmount = taxableAmount; }
    public BigDecimal getDeclaredTax() { return declaredTax; }
    public void setDeclaredTax(BigDecimal declaredTax) { this.declaredTax = declaredTax; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
