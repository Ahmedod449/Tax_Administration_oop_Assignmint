package com.auca.penalty;

import com.auca.exceptions.ValidationException;
import com.auca.interfaces.Identifiable;
import com.auca.interfaces.Validatable;
import com.auca.taxobligation.TaxObligation;
import java.math.BigDecimal;

public class Penalty implements Identifiable, Validatable {
    private String penaltyId;
    private TaxObligation obligation;
    private String penaltyType;
    private BigDecimal baseAmount;
    private BigDecimal penaltyRate;
    private BigDecimal penaltyAmount;

    public Penalty(String penaltyId, TaxObligation obligation, String penaltyType,
                   BigDecimal baseAmount, BigDecimal penaltyRate, BigDecimal penaltyAmount) {
        this.penaltyId = penaltyId;
        this.obligation = obligation;
        this.penaltyType = penaltyType;
        this.baseAmount = baseAmount;
        this.penaltyRate = penaltyRate;
        this.penaltyAmount = penaltyAmount;
    }

    @Override
    public String getId() { return penaltyId; }

    @Override
    public String getDisplayName() { return "Penalty " + penaltyId + " [" + penaltyType + "]"; }

    @Override
    public boolean isActive() { return penaltyAmount != null && penaltyAmount.compareTo(BigDecimal.ZERO) > 0; }

    @Override
    public void validate() throws ValidationException {
        if (penaltyId == null || penaltyId.trim().length() < 3) {
            throw new ValidationException("Penalty ID is required.");
        }
        if (obligation == null) {
            throw new ValidationException("Penalty requires an obligation.");
        }
        if (penaltyType == null || penaltyType.trim().length() < 2) {
            throw new ValidationException("Penalty type is required.");
        }
        if (baseAmount == null || baseAmount.compareTo(BigDecimal.ZERO) < 0 || baseAmount.scale() > 2) {
            throw new ValidationException("Base amount must be >= 0 and max 2 decimals.");
        }
        if (penaltyRate == null || penaltyRate.compareTo(BigDecimal.ZERO) < 0
                || penaltyRate.compareTo(new BigDecimal("100")) > 0) {
            throw new ValidationException("Penalty rate must be between 0 and 100.");
        }
        if (penaltyAmount == null || penaltyAmount.compareTo(BigDecimal.ZERO) < 0
                || penaltyAmount.scale() > 2
                || penaltyAmount.compareTo(new BigDecimal("999999999999.99")) > 0) {
            throw new ValidationException("Penalty amount must be >= 0, <= 999999999999.99, and max 2 decimals.");
        }
    }

    @Override
    public String getSummary() {
        return getDisplayName() + " | Base: " + baseAmount + " | Rate: " + penaltyRate + "% | Amount: " + penaltyAmount;
    }

    @Override
    public void printDetails() {
        System.out.println(getSummary());
    }

    public String getPenaltyId() { return penaltyId; }
    public void setPenaltyId(String penaltyId) { this.penaltyId = penaltyId; }
    public TaxObligation getObligation() { return obligation; }
    public void setObligation(TaxObligation obligation) { this.obligation = obligation; }
    public String getPenaltyType() { return penaltyType; }
    public void setPenaltyType(String penaltyType) { this.penaltyType = penaltyType; }
    public BigDecimal getBaseAmount() { return baseAmount; }
    public void setBaseAmount(BigDecimal baseAmount) { this.baseAmount = baseAmount; }
    public BigDecimal getPenaltyRate() { return penaltyRate; }
    public void setPenaltyRate(BigDecimal penaltyRate) { this.penaltyRate = penaltyRate; }
    public BigDecimal getPenaltyAmount() { return penaltyAmount; }
    public void setPenaltyAmount(BigDecimal penaltyAmount) { this.penaltyAmount = penaltyAmount; }
}