package com.auca.abstracts;

import com.auca.exceptions.ValidationException;
import com.auca.interfaces.Identifiable;
import com.auca.interfaces.Validatable;
import java.time.LocalDate;

public abstract class TaxParty implements Identifiable, Validatable {
    private String partyId;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private LocalDate dateOfBirth;

    protected TaxParty() {
        this("PTY-0001", "Default", "Name", "default@example.com", "+250780000000", LocalDate.of(1995, 1, 1));
    }

    protected TaxParty(String partyId, String firstName, String lastName,
                       String email, String phoneNumber, LocalDate dateOfBirth) {
        this.partyId = partyId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.dateOfBirth = dateOfBirth;
    }
    @Override
    public String getId() {
        return partyId;
    }

    @Override
    public String getDisplayName() {
        return firstName + " " + lastName + " [" + partyId + "]";
    }

    @Override
    public void validate() throws ValidationException {
        if (partyId == null || !partyId.trim().matches("[A-Za-z0-9_-]{4,30}")) {
            throw new ValidationException("Party ID must be 4-30 characters (letters, digits, -, _).");
        }
        if (firstName == null || firstName.trim().length() < 2 || firstName.trim().length() > 60) {
            throw new ValidationException("First name must be between 2 and 60 characters.");
        }
        if (lastName == null || lastName.trim().length() < 2 || lastName.trim().length() > 60) {
            throw new ValidationException("Last name must be between 2 and 60 characters.");
        }
        if (email == null || email.trim().length() > 120 || !email.trim().matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            throw new ValidationException("Email must be valid and at most 120 characters.");
        }
        if (phoneNumber == null || !phoneNumber.trim().matches("^\\+?\\d{10,15}$")) {
            throw new ValidationException("Phone number must be 10-15 digits with optional leading +.");
        }
        if (dateOfBirth == null || dateOfBirth.isAfter(LocalDate.now())) {
            throw new ValidationException("Date of birth must be a valid date not in the future.");
        }
    }
    @Override
    public String getSummary() {
        return getDisplayName() + " | Email: " + email + " | Phone: " + phoneNumber;
    }

    @Override
    public void printDetails() {
        System.out.println(getSummary() + " | DOB: " + dateOfBirth);
    }

    public String getPartyId() { return partyId; }
    public void setPartyId(String partyId) { this.partyId = partyId; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
}
