package com.auca.corporatetaxpayer;

import com.auca.abstracts.RegisteredTaxpayer;
import com.auca.exceptions.ValidationException;
import java.math.BigDecimal;
import java.time.LocalDate;

public class CorporateTaxpayer extends RegisteredTaxpayer {
    private String companyRegistrationNo;
    private String legalName;
    private LocalDate incorporationDate;
    private String businessSector;
    private String authorizedRepresentative;
    private BigDecimal annualTurnover;

    public CorporateTaxpayer() {
        super();
        this.companyRegistrationNo = "RC-00001";
        this.legalName = "Default Corp Ltd";
        this.incorporationDate = LocalDate.now().minusYears(2);
        this.businessSector = "Services";
        this.authorizedRepresentative = "Authorized Rep";
        this.annualTurnover = BigDecimal.ZERO;
    }

    public CorporateTaxpayer(String partyId, String firstName, String lastName,
                             String email, String phoneNumber, LocalDate dateOfBirth,
                             String tin, LocalDate registrationDate, String taxpayerStatus,
                             String district, String sector, String taxOffice,
                             String companyRegistrationNo, String legalName, LocalDate incorporationDate,
                             String businessSector, String authorizedRepresentative, BigDecimal annualTurnover) {
        super(partyId, firstName, lastName, email, phoneNumber, dateOfBirth,
                tin, registrationDate, taxpayerStatus, district, sector, taxOffice);
        this.companyRegistrationNo = companyRegistrationNo;
        this.legalName = legalName;
        this.incorporationDate = incorporationDate;
        this.businessSector = businessSector;
        this.authorizedRepresentative = authorizedRepresentative;
        this.annualTurnover = annualTurnover;
    }

    @Override
    public void validate() throws ValidationException {
        super.validate();
        if (companyRegistrationNo == null || !companyRegistrationNo.trim().matches("[A-Z0-9-]{5,30}")) {
            throw new ValidationException("Company registration no must be 5-30 uppercase letters, digits, or hyphens.");
        }
        if (legalName == null || legalName.trim().length() < 3 || legalName.trim().length() > 120) {
            throw new ValidationException("Legal name must be 3-120 characters.");
        }
        if (incorporationDate == null || incorporationDate.isAfter(LocalDate.now())) {
            throw new ValidationException("Incorporation date cannot be in the future.");
        }
        if (getRegistrationDate() != null && incorporationDate.isAfter(getRegistrationDate())) {
            throw new ValidationException("Incorporation date must precede registration date.");
        }
        if (businessSector == null || businessSector.trim().length() < 2) {
            throw new ValidationException("Business sector is required.");
        }
        if (authorizedRepresentative == null || authorizedRepresentative.trim().length() < 2) {
            throw new ValidationException("Authorized representative is required.");
        }
        if (annualTurnover == null || annualTurnover.compareTo(BigDecimal.ZERO) < 0
                || annualTurnover.scale() > 2
                || annualTurnover.compareTo(new BigDecimal("999999999999.99")) > 0) {
            throw new ValidationException("Annual turnover must be >= 0, <= 999999999999.99, and max 2 decimals.");
        }
    }

    @Override
    public String getDisplayName() {
        return legalName + " [Corporate - " + getTin() + "]";
    }

    @Override
    public String getSummary() {
        return super.getSummary() + " | RegNo: " + companyRegistrationNo + " | Turnover: " + annualTurnover;
    }

    @Override
    public void printDetails() {
        System.out.println(getSummary() + " | IncDate: " + incorporationDate
                + " | Sector: " + businessSector + " | Rep: " + authorizedRepresentative);
    }

    public String getCompanyRegistrationNo() { return companyRegistrationNo; }
    public void setCompanyRegistrationNo(String companyRegistrationNo) { this.companyRegistrationNo = companyRegistrationNo; }
    public String getLegalName() { return legalName; }
    public void setLegalName(String legalName) { this.legalName = legalName; }
    public LocalDate getIncorporationDate() { return incorporationDate; }
    public void setIncorporationDate(LocalDate incorporationDate) { this.incorporationDate = incorporationDate; }
    public String getBusinessSector() { return businessSector; }
    public void setBusinessSector(String businessSector) { this.businessSector = businessSector; }
    public String getAuthorizedRepresentative() { return authorizedRepresentative; }
    public void setAuthorizedRepresentative(String authorizedRepresentative) { this.authorizedRepresentative = authorizedRepresentative; }
    public BigDecimal getAnnualTurnover() { return annualTurnover; }
    public void setAnnualTurnover(BigDecimal annualTurnover) { this.annualTurnover = annualTurnover; }
}

