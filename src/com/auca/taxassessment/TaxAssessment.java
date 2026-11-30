package com.auca.taxassessment;

import com.auca.exceptions.ValidationException;
import com.auca.interfaces.Identifiable;
import com.auca.interfaces.Validatable;
import com.auca.taxdeclaration.TaxDeclaration;
import java.math.BigDecimal;
import java.time.LocalDate;

public class TaxAssessment implements Identifiable, Validatable {
    private String assessmentId;
    private TaxDeclaration declaration;
    private BigDecimal assessedTax;
    private BigDecimal adjustmentAmount;
    private LocalDate assessmentDate;
    private String status;

    public TaxAssessment(String assessmentId, TaxDeclaration declaration,
                         BigDecimal assessedTax, BigDecimal adjustmentAmount,
                         LocalDate assessmentDate, String status) {
        this.assessmentId = assessmentId;
        this.declaration = declaration;
        this.assessedTax = assessedTax;
        this.adjustmentAmount = adjustmentAmount;
        this.assessmentDate = assessmentDate;
        this.status = status;
    }

    public BigDecimal getTotalAmount() {
        BigDecimal base = assessedTax == null ? BigDecimal.ZERO : assessedTax;
        BigDecimal adj = adjustmentAmount == null ? BigDecimal.ZERO : adjustmentAmount;
        return base.add(adj);
    }

    @Override
    public String getId() { return assessmentId; }

    @Override
    public String getDisplayName() { return "Assessment " + assessmentId + " [" + status + "]"; }

    @Override
    public boolean isActive() { return !"CANCELLED".equalsIgnoreCase(status); }

    @Override
    public void validate() throws ValidationException {
        if (assessmentId == null || assessmentId.trim().length() < 3) {
            throw new ValidationException("Assessment ID is required.");
        }
        if (declaration == null || "REJECTED".equalsIgnoreCase(declaration.getStatus())) {
            throw new ValidationException("Rejected declarations cannot be assessed.");
        }
        if (assessedTax == null || assessedTax.compareTo(BigDecimal.ZERO) < 0
                || assessedTax.scale() > 2
                || assessedTax.compareTo(new BigDecimal("999999999999.99")) > 0) {
            throw new ValidationException("Assessed tax must be >= 0, <= 999999999999.99, and max 2 decimals.");
        }
        if (adjustmentAmount == null || adjustmentAmount.scale() > 2
                || getTotalAmount().compareTo(BigDecimal.ZERO) < 0
                || getTotalAmount().compareTo(new BigDecimal("999999999999.99")) > 0) {
            throw new ValidationException("Assessment total must be >= 0, <= 999999999999.99, and max 2 decimals.");
        }
        if (assessmentDate == null || assessmentDate.isAfter(LocalDate.now())) {
            throw new ValidationException("Assessment date cannot be in the future.");
        }
        if (status == null ||
                (!status.equals("DRAFT") && !status.equals("CONFIRMED") && !status.equals("CANCELLED"))) {
            throw new ValidationException("Status must be DRAFT, CONFIRMED, or CANCELLED.");
        }
    }

    @Override
    public String getSummary() {
        return getDisplayName() + " | Total: " + getTotalAmount() + " | Date: " + assessmentDate;
    }

    @Override
    public void printDetails() {
        System.out.println(getSummary() + " | Base: " + assessedTax + " | Adj: " + adjustmentAmount);
    }

    public String getAssessmentId() { return assessmentId; }
    public void setAssessmentId(String assessmentId) { this.assessmentId = assessmentId; }
    public TaxDeclaration getDeclaration() { return declaration; }
    public void setDeclaration(TaxDeclaration declaration) { this.declaration = declaration; }
    public BigDecimal getAssessedTax() { return assessedTax; }
    public void setAssessedTax(BigDecimal assessedTax) { this.assessedTax = assessedTax; }
    public BigDecimal getAdjustmentAmount() { return adjustmentAmount; }
    public void setAdjustmentAmount(BigDecimal adjustmentAmount) { this.adjustmentAmount = adjustmentAmount; }
    public LocalDate getAssessmentDate() { return assessmentDate; }
    public void setAssessmentDate(LocalDate assessmentDate) { this.assessmentDate = assessmentDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}