package com.auca.individualtaxpayer;

import com.auca.abstracts.RegisteredTaxpayer;
import com.auca.exceptions.ValidationException;
import java.math.BigDecimal;
import java.time.LocalDate;

public class IndividualTaxpayer extends RegisteredTaxpayer {
    private String nationalId;
    private String occupation;
    private String businessName;
    private LocalDate businessStartDate;
    private BigDecimal annualTurnover;
    private boolean resident;

    public IndividualTaxpayer() {
        super();
        this.nationalId = "1199500000000000";
        this.occupation = "Trader";
        this.businessName = "General Trade";
        this.businessStartDate = LocalDate.now().minusYears(1);
        this.annualTurnover = BigDecimal.ZERO;
        this.resident = true;
    }

    public IndividualTaxpayer(String partyId, String firstName, String lastName,
                              String email, String phoneNumber, LocalDate dateOfBirth,
                              String tin, LocalDate registrationDate, String taxpayerStatus,
                              String district, String sector, String taxOffice,
                              String nationalId, String occupation, String businessName,
                              LocalDate businessStartDate, BigDecimal annualTurnover, boolean resident) {
        super(partyId, firstName, lastName, email, phoneNumber, dateOfBirth,
                tin, registrationDate, taxpayerStatus, district, sector, taxOffice);
        this.nationalId = nationalId;
        this.occupation = occupation;
        this.businessName = businessName;
        this.businessStartDate = businessStartDate;
        this.annualTurnover = annualTurnover;
        this.resident = resident;
    }
    @Override
    public void validate() throws ValidationException {
        super.validate();
        if (nationalId == null || !nationalId.trim().matches("\\d{16}")) {
            throw new ValidationException("National ID must be exactly 16 digits.");
        }
        if (occupation == null || occupation.trim().length() < 2 || occupation.trim().length() > 60) {
            throw new ValidationException("Occupation must be 2-60 characters.");
        }
        if (businessName == null || businessName.trim().length() < 2 || businessName.trim().length() > 120) {
            throw new ValidationException("Business name must be 2-120 characters.");
        }
        if (businessStartDate == null || businessStartDate.isAfter(LocalDate.now())) {
            throw new ValidationException("Business start date cannot be in the future.");
        }
        if (getRegistrationDate() != null && businessStartDate.isBefore(getDateOfBirth())) {
            throw new ValidationException("Business start date must not precede date of birth.");
        }
        if (annualTurnover == null || annualTurnover.compareTo(BigDecimal.ZERO) < 0
                || annualTurnover.scale() > 2
                || annualTurnover.compareTo(new BigDecimal("999999999999.99")) > 0) {
            throw new ValidationException("Annual turnover must be >= 0, <= 999999999999.99, and max 2 decimals.");
        }
    }

    @Override
    public String getDisplayName() {
        return getFirstName() + " " + getLastName() + " [Individual - " + getTin() + "]";
    }

    @Override
    public String getSummary() {
        return super.getSummary() + " | NID: " + nationalId + " | Turnover: " + annualTurnover
                + " | Resident: " + (resident ? "YES" : "NO");
    }

    @Override
    public void printDetails() {
        System.out.println(getSummary() + " | Occupation: " + occupation
                + " | Business: " + businessName + " (" + businessStartDate + ")");
    }

    public String getNationalId() { return nationalId; }
    public void setNationalId(String nationalId) { this.nationalId = nationalId; }
    public String getOccupation() { return occupation; }
    public void setOccupation(String occupation) { this.occupation = occupation; }
    public String getBusinessName() { return businessName; }
    public void setBusinessName(String businessName) { this.businessName = businessName; }
    public LocalDate getBusinessStartDate() { return businessStartDate; }
    public void setBusinessStartDate(LocalDate businessStartDate) { this.businessStartDate = businessStartDate; }
    public BigDecimal getAnnualTurnover() { return annualTurnover; }
    public void setAnnualTurnover(BigDecimal annualTurnover) { this.annualTurnover = annualTurnover; }
    public boolean isResident() { return resident; }
    public void setResident(boolean resident) { this.resident = resident; }
}