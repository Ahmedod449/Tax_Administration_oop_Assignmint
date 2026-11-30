package com.auca.abstracts;

import com.auca.exceptions.ValidationException;
import java.time.LocalDate;

public abstract class RegisteredTaxpayer extends TaxParty {
    private String tin;
    private LocalDate registrationDate;
    private String taxpayerStatus;
    private String district;
    private String sector;
    private String taxOffice;

    protected RegisteredTaxpayer() {
        super();
    }

    protected RegisteredTaxpayer(String partyId, String firstName, String lastName,
                                 String email, String phoneNumber, LocalDate dateOfBirth,
                                 String tin, LocalDate registrationDate, String taxpayerStatus,
                                 String district, String sector, String taxOffice) {
        super(partyId, firstName, lastName, email, phoneNumber, dateOfBirth);
        this.tin = tin;
        this.registrationDate = registrationDate;
        this.taxpayerStatus = taxpayerStatus;
        this.district = district;
        this.sector = sector;
        this.taxOffice = taxOffice;
    }

    @Override
    public boolean isActive() {
        return "ACTIVE".equalsIgnoreCase(taxpayerStatus);
    }

    @Override
    public void validate() throws ValidationException {
        super.validate();
        if (tin == null || !tin.trim().matches("\\d{9}")) {
            throw new ValidationException("TIN must be exactly 9 digits.");
        }
        if (registrationDate == null || registrationDate.isAfter(LocalDate.now())) {
            throw new ValidationException("Registration date cannot be in the future.");
        }
        if (getDateOfBirth() != null && registrationDate.isBefore(getDateOfBirth())) {
            throw new ValidationException("DOB must precede registration date.");
        }
        if (taxpayerStatus == null ||
                (!taxpayerStatus.equals("ACTIVE") && !taxpayerStatus.equals("SUSPENDED") && !taxpayerStatus.equals("INACTIVE"))) {
            throw new ValidationException("Status must be ACTIVE, SUSPENDED, or INACTIVE.");
        }
        if (isBlank(district) || isBlank(sector) || isBlank(taxOffice)) {
            throw new ValidationException("District, sector, and tax office are required.");
        }
    }

    private boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }

    @Override
    public String getSummary() {
        return super.getSummary() + " | TIN: " + tin + " | Status: " + taxpayerStatus + " | Office: " + taxOffice;
    }

    @Override
    public void printDetails() {
        System.out.println(getSummary() + " | DOB: " + getDateOfBirth() + " | Reg: " + registrationDate);
    }

    public String getTin() { return tin; }
    public void setTin(String tin) { this.tin = tin; }
    public LocalDate getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(LocalDate registrationDate) { this.registrationDate = registrationDate; }
    public String getTaxpayerStatus() { return taxpayerStatus; }
    public void setTaxpayerStatus(String taxpayerStatus) { this.taxpayerStatus = taxpayerStatus; }
    public String getDistrict() { return district; }
    public void setDistrict(String district) { this.district = district; }
    public String getSector() { return sector; }
    public void setSector(String sector) { this.sector = sector; }
    public String getTaxOffice() { return taxOffice; }
    public void setTaxOffice(String taxOffice) { this.taxOffice = taxOffice; }
}