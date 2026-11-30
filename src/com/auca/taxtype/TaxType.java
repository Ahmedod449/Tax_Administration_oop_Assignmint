package com.auca.taxtype;

import com.auca.exceptions.ValidationException;
import com.auca.interfaces.Identifiable;
import com.auca.interfaces.Validatable;
import java.math.BigDecimal;

public class TaxType implements Identifiable, Validatable {
    private String taxTypeId;
    private String taxCode;
    private String taxName;
    private BigDecimal rate;
    private String filingFrequency;
    private boolean active;

    public TaxType(String taxTypeId, String taxCode, String taxName,
                   BigDecimal rate, String filingFrequency, boolean active) {
        this.taxTypeId = taxTypeId;
        this.taxCode = taxCode;
        this.taxName = taxName;
        this.rate = rate;
        this.filingFrequency = filingFrequency;
        this.active = active;
    }

    @Override
    public String getId() { return taxTypeId; }

    @Override
    public String getDisplayName() { return taxName + " (" + taxCode + ")"; }

    @Override
    public boolean isActive() { return active; }

    @Override
    public void validate() throws ValidationException {
        if (taxTypeId == null || taxTypeId.trim().length() < 2) {
            throw new ValidationException("Tax Type ID is required.");
        }
        if (taxCode == null || taxCode.trim().length() < 2) {
            throw new ValidationException("Tax code is required.");
        }
        if (taxName == null || taxName.trim().length() < 2) {
            throw new ValidationException("Tax name is required.");
        }
        if (rate == null || rate.compareTo(BigDecimal.ZERO) < 0 || rate.compareTo(new BigDecimal("100")) > 0) {
            throw new ValidationException("Rate must be between 0 and 100 inclusive.");
        }
        if (filingFrequency == null ||
                (!filingFrequency.equals("MONTHLY") && !filingFrequency.equals("QUARTERLY") && !filingFrequency.equals("ANNUAL"))) {
            throw new ValidationException("Filing frequency must be MONTHLY, QUARTERLY, or ANNUAL.");
        }
    }

    @Override
    public String getSummary() {
        return getDisplayName() + " | Rate: " + rate + "% | Freq: " + filingFrequency
                + " | Active: " + (active ? "YES" : "NO");
    }

    @Override
    public void printDetails() {
        System.out.println(getSummary() + " | ID: " + taxTypeId);
    }

    public String getTaxTypeId() { return taxTypeId; }
    public void setTaxTypeId(String taxTypeId) { this.taxTypeId = taxTypeId; }
    public String getTaxCode() { return taxCode; }
    public void setTaxCode(String taxCode) { this.taxCode = taxCode; }
    public String getTaxName() { return taxName; }
    public void setTaxName(String taxName) { this.taxName = taxName; }
    public BigDecimal getRate() { return rate; }
    public void setRate(BigDecimal rate) { this.rate = rate; }
    public String getFilingFrequency() { return filingFrequency; }
    public void setFilingFrequency(String filingFrequency) { this.filingFrequency = filingFrequency; }
    public boolean isTypeActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
