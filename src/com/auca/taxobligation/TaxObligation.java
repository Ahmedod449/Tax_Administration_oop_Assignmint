package com.auca.taxobligation;

import com.auca.abstracts.RegisteredTaxpayer;
import com.auca.exceptions.ValidationException;
import com.auca.interfaces.Identifiable;
import com.auca.interfaces.Validatable;
import com.auca.taxtype.TaxType;
import java.time.LocalDate;

public class TaxObligation implements Identifiable, Validatable {
    private String obligationId;
    private RegisteredTaxpayer taxpayer;
    private TaxType taxType;
    private LocalDate periodStart;
    private LocalDate periodEnd;
    private LocalDate dueDate;

    public TaxObligation(String obligationId, RegisteredTaxpayer taxpayer, TaxType taxType,
                         LocalDate periodStart, LocalDate periodEnd, LocalDate dueDate) {
        this.obligationId = obligationId;
        this.taxpayer = taxpayer;
        this.taxType = taxType;
        this.periodStart = periodStart;
        this.periodEnd = periodEnd;
        this.dueDate = dueDate;
    }

    @Override
    public String getId() { return obligationId; }

    @Override
    public String getDisplayName() {
        String tp = taxpayer != null ? taxpayer.getDisplayName() : "N/A";
        String tt = taxType != null ? taxType.getDisplayName() : "N/A";
        return "Obligation " + obligationId + " - " + tt + " (" + tp + ")";
    }

    @Override
    public boolean isActive() {
        return taxpayer != null && taxpayer.isActive() && taxType != null && taxType.isActive();
    }

    @Override
    public void validate() throws ValidationException {
        if (obligationId == null || obligationId.trim().length() < 3) {
            throw new ValidationException("Obligation ID is required.");
        }
        if (taxpayer == null || !taxpayer.isActive()) {
            throw new ValidationException("Obligation requires an active registered taxpayer.");
        }
        if (taxType == null || !taxType.isActive()) {
            throw new ValidationException("Obligation requires an active tax type.");
        }
        if (periodStart == null || periodEnd == null || periodStart.isAfter(periodEnd)) {
            throw new ValidationException("Period start must be on or before period end.");
        }
        if (dueDate == null || dueDate.isBefore(periodEnd)) {
            throw new ValidationException("Due date must not precede period end.");
        }
    }

    @Override
    public String getSummary() {
        return getDisplayName() + " | Period: " + periodStart + " to " + periodEnd + " | Due: " + dueDate;
    }

    @Override
    public void printDetails() {
        System.out.println(getSummary());
    }

    public String getObligationId() { return obligationId; }
    public void setObligationId(String obligationId) { this.obligationId = obligationId; }
    public RegisteredTaxpayer getTaxpayer() { return taxpayer; }
    public void setTaxpayer(RegisteredTaxpayer taxpayer) { this.taxpayer = taxpayer; }
    public TaxType getTaxType() { return taxType; }
    public void setTaxType(TaxType taxType) { this.taxType = taxType; }
    public LocalDate getPeriodStart() { return periodStart; }
    public void setPeriodStart(LocalDate periodStart) { this.periodStart = periodStart; }
    public LocalDate getPeriodEnd() { return periodEnd; }
    public void setPeriodEnd(LocalDate periodEnd) { this.periodEnd = periodEnd; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
}
