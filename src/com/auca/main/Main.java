package com.auca.main;

import com.auca.abstracts.RegisteredTaxpayer;
import com.auca.abstracts.TaxParty;
import com.auca.corporatetaxpayer.CorporateTaxpayer;
import com.auca.exceptions.*;
import com.auca.individualtaxpayer.IndividualTaxpayer;
import com.auca.interfaces.Identifiable;
import com.auca.penalty.Penalty;
import com.auca.revenueofficer.RevenueOfficer;
import com.auca.taxassessment.TaxAssessment;
import com.auca.taxclearance.TaxClearance;
import com.auca.taxdeclaration.TaxDeclaration;
import com.auca.taxobligation.TaxObligation;
import com.auca.taxpayment.TaxPayment;
import com.auca.taxrefund.TaxRefund;
import com.auca.taxtype.TaxType;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final BigDecimal MAX_MONEY = new BigDecimal("999999999999.99");
    private static final BigDecimal HUNDRED = new BigDecimal("100");
    private static final BigDecimal TAX_TOLERANCE = new BigDecimal("0.01");
    private static final BigDecimal DEFAULT_PENALTY_RATE = new BigDecimal("5.00");

    private static final IndividualTaxpayer[] INDIVIDUALS = new IndividualTaxpayer[100];
    private static int individualCount = 0;

    private static final CorporateTaxpayer[] CORPORATES = new CorporateTaxpayer[100];
    private static int corporateCount = 0;

    private static final RevenueOfficer[] OFFICERS = new RevenueOfficer[100];
    private static int officerCount = 0;

    private static final TaxType[] TAX_TYPES = new TaxType[100];
    private static int taxTypeCount = 0;

    private static final TaxObligation[] OBLIGATIONS = new TaxObligation[200];
    private static int obligationCount = 0;

    private static final TaxDeclaration[] DECLARATIONS = new TaxDeclaration[200];
    private static int declarationCount = 0;

    private static final TaxAssessment[] ASSESSMENTS = new TaxAssessment[200];
    private static int assessmentCount = 0;

    private static final TaxPayment[] PAYMENTS = new TaxPayment[300];
    private static int paymentCount = 0;

    private static final Penalty[] PENALTIES = new Penalty[200];
    private static int penaltyCount = 0;

    private static final TaxRefund[] REFUNDS = new TaxRefund[200];
    private static int refundCount = 0;

    private static final TaxClearance[] CLEARANCES = new TaxClearance[200];
    private static int clearanceCount = 0;

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            printMenu();
            String choice = SCANNER.nextLine().trim();
            switch (choice) {
                case "1" -> registerIndividualTaxpayerForm();
                case "2" -> registerCorporateTaxpayerForm();
                case "3" -> registerRevenueOfficerForm();
                case "4" -> registerTaxTypeForm();
                case "5" -> createTaxObligationForm();
                case "6" -> fileTaxDeclarationForm();
                case "7" -> assessDeclarationForm();
                case "8" -> confirmAssessmentAction();
                case "9" -> viewAllRecords();
                case "10" -> viewDeclarationHistory();
                case "11" -> viewAssessmentHistory();
                case "12" -> recordTaxPaymentForm();
                case "13" -> calculateOrRecordPenaltyForm();
                case "14" -> requestOrApproveRefundForm();
                case "15" -> requestOrIssueTaxClearanceForm();
                case "16" -> searchRecordByIdOrTin();
                case "17" -> updateEligibleRecord();
                case "18" -> viewTaxpayerStatement();
                case "19" -> viewOutstandingBalances();
                case "20" -> viewTaxReports();
                case "21" -> demonstratePolymorphism();
                case "0" -> {
                    running = false;
                    System.out.println("Exiting Tax Administration Management System.");
                }
                default -> System.out.println("Invalid option. Please choose between 0 and 21.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n=== TAX ADMINISTRATION MANAGEMENT SYSTEM ===");
        System.out.println("1  Register Individual Taxpayer      12 Record Tax Payment");
        System.out.println("2  Register Corporate Taxpayer       13 Calculate / Record Penalty");
        System.out.println("3  Register Revenue Officer          14 Request / Approve Refund");
        System.out.println("4  Register Tax Type                 15 Request / Issue Tax Clearance");
        System.out.println("5  Create Tax Obligation             16 Search Record by ID / TIN");
        System.out.println("6  File Tax Declaration              17 Update Eligible Record");
        System.out.println("7  Assess Declaration                18 View Taxpayer Statement");
        System.out.println("8  Confirm Assessment                19 View Outstanding Balances");
        System.out.println("9  View All Records                  20 View Tax Reports");
        System.out.println("10 View Declaration History          21 Demonstrate Polymorphism");
        System.out.println("11 View Assessment History            0 Exit");
        System.out.print("Select option: ");
    }

    private static void registerIndividualTaxpayerForm() {
        if (individualCount >= INDIVIDUALS.length) {
            System.out.println("Individual taxpayer storage capacity reached.");
            return;
        }
        String[] v = new String[18];
        int step = 1;
        while (step <= 4) {
            if (step == 1) {
                System.out.println("\n--- STEP 1 OF 4: PERSONAL DETAILS ---");
                v[0] = promptField("01 Party ID [String, unique, 4-30]", v[0]);
                if (v[0] == null) { System.out.println("Form cancelled. Nothing saved."); return; }
                v[1] = promptField("02 First name [String, 2-60]", v[1]);
                if (v[1] == null) { System.out.println("Form cancelled. Nothing saved."); return; }
                v[2] = promptField("03 Last name [String, 2-60]", v[2]);
                if (v[2] == null) { System.out.println("Form cancelled. Nothing saved."); return; }
                v[3] = promptField("04 Email [String, <=120, valid email]", v[3]);
                if (v[3] == null) { System.out.println("Form cancelled. Nothing saved."); return; }
                v[4] = promptField("05 Phone [String, 10-15 digits, optional +]", v[4]);
                if (v[4] == null) { System.out.println("Form cancelled. Nothing saved."); return; }
                v[5] = promptField("06 Date of birth [LocalDate, YYYY-MM-DD]", v[5]);
                if (v[5] == null) { System.out.println("Form cancelled. Nothing saved."); return; }
                String nav = promptNav(false);
                if ("CANCEL".equals(nav)) { System.out.println("Form cancelled. Nothing saved."); return; }
                step = 2;
            } else if (step == 2) {
                System.out.println("\n--- STEP 2 OF 4: REGISTRATION & LOCATION ---");
                v[6] = promptField("07 TIN [String, unique 9 digits]", v[6]);
                if (v[6] == null) { System.out.println("Form cancelled. Nothing saved."); return; }
                v[7] = promptField("08 Registration date [LocalDate, YYYY-MM-DD]", v[7]);
                if (v[7] == null) { System.out.println("Form cancelled. Nothing saved."); return; }
                v[8] = promptField("09 Taxpayer status [ACTIVE|SUSPENDED|INACTIVE]", v[8]);
                if (v[8] == null) { System.out.println("Form cancelled. Nothing saved."); return; }
                v[9] = promptField("10 District [String, non-blank]", v[9]);
                if (v[9] == null) { System.out.println("Form cancelled. Nothing saved."); return; }
                v[10] = promptField("11 Sector [String, non-blank]", v[10]);
                if (v[10] == null) { System.out.println("Form cancelled. Nothing saved."); return; }
                v[11] = promptField("12 Tax office [String, non-blank]", v[11]);
                if (v[11] == null) { System.out.println("Form cancelled. Nothing saved."); return; }
                String nav = promptNav(true);
                if ("CANCEL".equals(nav)) { System.out.println("Form cancelled. Nothing saved."); return; }
                step = "BACK".equals(nav) ? 1 : 3;
            } else if (step == 3) {
                System.out.println("\n--- STEP 3 OF 4: INDIVIDUAL & TURNOVER DETAILS ---");
                v[12] = promptField("13 National ID [String, unique 16 digits]", v[12]);
                if (v[12] == null) { System.out.println("Form cancelled. Nothing saved."); return; }
                v[13] = promptField("14 Occupation [String, 2-60]", v[13]);
                if (v[13] == null) { System.out.println("Form cancelled. Nothing saved."); return; }
                v[14] = promptField("15 Business name [String, 2-120]", v[14]);
                if (v[14] == null) { System.out.println("Form cancelled. Nothing saved."); return; }
                v[15] = promptField("16 Business start date [LocalDate, YYYY-MM-DD]", v[15]);
                if (v[15] == null) { System.out.println("Form cancelled. Nothing saved."); return; }
                v[16] = promptField("17 Annual turnover [BigDecimal, 0..999999999999.99]", v[16]);
                if (v[16] == null) { System.out.println("Form cancelled. Nothing saved."); return; }
                v[17] = promptField("18 Resident [boolean: YES or NO]", v[17]);
                if (v[17] == null) { System.out.println("Form cancelled. Nothing saved."); return; }
                String nav = promptNav(true);
                if ("CANCEL".equals(nav)) { System.out.println("Form cancelled. Nothing saved."); return; }
                step = "BACK".equals(nav) ? 2 : 4;
            } else {
                String[] labels = {
                        "01 Party ID", "02 First name", "03 Last name", "04 Email", "05 Phone", "06 Date of birth",
                        "07 TIN", "08 Registration date", "09 Status", "10 District", "11 Sector", "12 Tax office",
                        "13 National ID", "14 Occupation", "15 Business name", "16 Business start date",
                        "17 Annual turnover", "18 Resident"
                };
                String action = reviewAndEdit(labels, v);
                if ("CANCEL".equals(action)) { System.out.println("Form cancelled. Nothing saved."); return; }
                if ("BACK".equals(action)) { step = 3; continue; }
                if ("SAVE".equals(action)) {
                    try {
                        IndividualTaxpayer ind = new IndividualTaxpayer(
                                v[0].trim(), v[1].trim(), v[2].trim(), v[3].trim(), v[4].trim(), parseDateStrict(v[5]),
                                v[6].trim(), parseDateStrict(v[7]), v[8].trim().toUpperCase(),
                                v[9].trim(), v[10].trim(), v[11].trim(),
                                v[12].trim(), v[13].trim(), v[14].trim(), parseDateStrict(v[15]),
                                parseMoneyStrict(v[16]), parseYesNo(v[17])
                        );
                        ind.validate();
                        checkUniquePartyId(ind.getPartyId());
                        checkUniqueTin(ind.getTin());
                        checkUniqueNationalId(ind.getNationalId());
                        INDIVIDUALS[individualCount++] = ind;
                        System.out.println("Saved Individual Taxpayer: " + ind.getDisplayName());
                        return;
                    } catch (ValidationException | DuplicateRecordException | DateTimeParseException | NumberFormatException ex) {
                        System.out.println("Save failed: " + ex.getMessage());
                    }
                }
            }
        }
    }

    private static void registerCorporateTaxpayerForm() {
        if (corporateCount >= CORPORATES.length) {
            System.out.println("Corporate taxpayer storage capacity reached.");
            return;
        }
        String[] v = new String[18];
        int step = 1;
        while (step <= 4) {
            if (step == 1) {
                System.out.println("\n--- STEP 1 OF 4: CONTACT / REPRESENTATIVE DETAILS ---");
                v[0] = promptField("01 Party ID [String, unique, 4-30]", v[0]);
                if (v[0] == null) { System.out.println("Cancelled."); return; }
                v[1] = promptField("02 First name [String, 2-60]", v[1]);
                if (v[1] == null) { System.out.println("Cancelled."); return; }
                v[2] = promptField("03 Last name [String, 2-60]", v[2]);
                if (v[2] == null) { System.out.println("Cancelled."); return; }
                v[3] = promptField("04 Email [String, <=120]", v[3]);
                if (v[3] == null) { System.out.println("Cancelled."); return; }
                v[4] = promptField("05 Phone [String, 10-15 digits]", v[4]);
                if (v[4] == null) { System.out.println("Cancelled."); return; }
                v[5] = promptField("06 Date of birth [LocalDate, YYYY-MM-DD]", v[5]);
                if (v[5] == null) { System.out.println("Cancelled."); return; }
                String nav = promptNav(false);
                if ("CANCEL".equals(nav)) { System.out.println("Cancelled."); return; }
                step = 2;
            } else if (step == 2) {
                System.out.println("\n--- STEP 2 OF 4: REGISTRATION & LOCATION ---");
                v[6] = promptField("07 TIN [String, unique 9 digits]", v[6]);
                if (v[6] == null) { System.out.println("Cancelled."); return; }
                v[7] = promptField("08 Registration date [LocalDate, YYYY-MM-DD]", v[7]);
                if (v[7] == null) { System.out.println("Cancelled."); return; }
                v[8] = promptField("09 Taxpayer status [ACTIVE|SUSPENDED|INACTIVE]", v[8]);
                if (v[8] == null) { System.out.println("Cancelled."); return; }
                v[9] = promptField("10 District [String]", v[9]);
                if (v[9] == null) { System.out.println("Cancelled."); return; }
                v[10] = promptField("11 Sector [String]", v[10]);
                if (v[10] == null) { System.out.println("Cancelled."); return; }
                v[11] = promptField("12 Tax office [String]", v[11]);
                if (v[11] == null) { System.out.println("Cancelled."); return; }
                String nav = promptNav(true);
                if ("CANCEL".equals(nav)) { System.out.println("Cancelled."); return; }
                step = "BACK".equals(nav) ? 1 : 3;
            } else if (step == 3) {
                System.out.println("\n--- STEP 3 OF 4: CORPORATE DETAILS ---");
                v[12] = promptField("13 Company reg no [String, unique, 5-30 A-Z0-9-]", v[12]);
                if (v[12] == null) { System.out.println("Cancelled."); return; }
                v[13] = promptField("14 Legal name [String, 3-120]", v[13]);
                if (v[13] == null) { System.out.println("Cancelled."); return; }
                v[14] = promptField("15 Incorporation date [LocalDate, YYYY-MM-DD]", v[14]);
                if (v[14] == null) { System.out.println("Cancelled."); return; }
                v[15] = promptField("16 Business sector [String]", v[15]);
                if (v[15] == null) { System.out.println("Cancelled."); return; }
                v[16] = promptField("17 Authorized representative [String]", v[16]);
                if (v[16] == null) { System.out.println("Cancelled."); return; }
                v[17] = promptField("18 Annual turnover [BigDecimal, 0..999999999999.99]", v[17]);
                if (v[17] == null) { System.out.println("Cancelled."); return; }
                String nav = promptNav(true);
                if ("CANCEL".equals(nav)) { System.out.println("Cancelled."); return; }
                step = "BACK".equals(nav) ? 2 : 4;
            } else {
                String[] labels = {
                        "01 Party ID", "02 First name", "03 Last name", "04 Email", "05 Phone", "06 DOB",
                        "07 TIN", "08 Reg date", "09 Status", "10 District", "11 Sector", "12 Tax office",
                        "13 Company reg no", "14 Legal name", "15 Incorporation date", "16 Business sector",
                        "17 Authorized rep", "18 Annual turnover"
                };
                String action = reviewAndEdit(labels, v);
                if ("CANCEL".equals(action)) { System.out.println("Cancelled."); return; }
                if ("BACK".equals(action)) { step = 3; continue; }
                if ("SAVE".equals(action)) {
                    try {
                        CorporateTaxpayer corp = new CorporateTaxpayer(
                                v[0].trim(), v[1].trim(), v[2].trim(), v[3].trim(), v[4].trim(), parseDateStrict(v[5]),
                                v[6].trim(), parseDateStrict(v[7]), v[8].trim().toUpperCase(),
                                v[9].trim(), v[10].trim(), v[11].trim(),
                                v[12].trim().toUpperCase(), v[13].trim(), parseDateStrict(v[14]),
                                v[15].trim(), v[16].trim(), parseMoneyStrict(v[17])
                        );
                        corp.validate();
                        checkUniquePartyId(corp.getPartyId());
                        checkUniqueTin(corp.getTin());
                        checkUniqueCompanyNo(corp.getCompanyRegistrationNo());
                        CORPORATES[corporateCount++] = corp;
                        System.out.println("Saved Corporate Taxpayer: " + corp.getDisplayName());
                        return;
                    } catch (ValidationException | DuplicateRecordException | DateTimeParseException | NumberFormatException ex) {
                        System.out.println("Save failed: " + ex.getMessage());
                    }
                }
            }
        }
    }

    private static void registerRevenueOfficerForm() {
        if (officerCount >= OFFICERS.length) {
            System.out.println("Revenue officer storage capacity reached.");
            return;
        }
        String[] v = new String[12];
        int step = 1;
        while (step <= 4) {
            if (step == 1) {
                System.out.println("\n--- STEP 1 OF 4: OFFICER PARTY DETAILS ---");
                v[0] = promptField("01 Party ID [String, unique, 4-30]", v[0]);
                if (v[0] == null) { System.out.println("Cancelled."); return; }
                v[1] = promptField("02 First name [String, 2-60]", v[1]);
                if (v[1] == null) { System.out.println("Cancelled."); return; }
                v[2] = promptField("03 Last name [String, 2-60]", v[2]);
                if (v[2] == null) { System.out.println("Cancelled."); return; }
                v[3] = promptField("04 Email [String, <=120]", v[3]);
                if (v[3] == null) { System.out.println("Cancelled."); return; }
                v[4] = promptField("05 Phone [String, 10-15 digits]", v[4]);
                if (v[4] == null) { System.out.println("Cancelled."); return; }
                v[5] = promptField("06 Date of birth [LocalDate, YYYY-MM-DD]", v[5]);
                if (v[5] == null) { System.out.println("Cancelled."); return; }
                String nav = promptNav(false);
                if ("CANCEL".equals(nav)) { System.out.println("Cancelled."); return; }
                step = 2;
            } else if (step == 2 || step == 3) {
                System.out.println("\n--- STEP " + step + " OF 4: OFFICER CREDENTIALS & AUTHORITY ---");
                v[6] = promptField("07 Staff number [String, unique, >=3]", v[6]);
                if (v[6] == null) { System.out.println("Cancelled."); return; }
                v[7] = promptField("08 Department [String]", v[7]);
                if (v[7] == null) { System.out.println("Cancelled."); return; }
                v[8] = promptField("09 Role [String]", v[8]);
                if (v[8] == null) { System.out.println("Cancelled."); return; }
                v[9] = promptField("10 Hire date [LocalDate, YYYY-MM-DD]", v[9]);
                if (v[9] == null) { System.out.println("Cancelled."); return; }
                v[10] = promptField("11 Approval limit [BigDecimal, 0..999999999999.99]", v[10]);
                if (v[10] == null) { System.out.println("Cancelled."); return; }
                v[11] = promptField("12 Active [boolean: YES or NO]", v[11]);
                if (v[11] == null) { System.out.println("Cancelled."); return; }
                String nav = promptNav(true);
                if ("CANCEL".equals(nav)) { System.out.println("Cancelled."); return; }
                step = "BACK".equals(nav) ? step - 1 : step + 1;
            } else {
                String[] labels = {
                        "01 Party ID", "02 First name", "03 Last name", "04 Email", "05 Phone", "06 DOB",
                        "07 Staff number", "08 Department", "09 Role", "10 Hire date", "11 Approval limit", "12 Active"
                };
                String action = reviewAndEdit(labels, v);
                if ("CANCEL".equals(action)) { System.out.println("Cancelled."); return; }
                if ("BACK".equals(action)) { step = 3; continue; }
                if ("SAVE".equals(action)) {
                    try {
                        RevenueOfficer off = new RevenueOfficer(
                                v[0].trim(), v[1].trim(), v[2].trim(), v[3].trim(), v[4].trim(), parseDateStrict(v[5]),
                                v[6].trim(), v[7].trim(), v[8].trim(), parseDateStrict(v[9]),
                                parseMoneyStrict(v[10]), parseYesNo(v[11])
                        );
                        off.validate();
                        checkUniquePartyId(off.getPartyId());
                        checkUniqueStaffNo(off.getStaffNumber());
                        OFFICERS[officerCount++] = off;
                        System.out.println("Saved Revenue Officer: " + off.getDisplayName());
                        return;
                    } catch (ValidationException | DuplicateRecordException | DateTimeParseException | NumberFormatException ex) {
                        System.out.println("Save failed: " + ex.getMessage());
                    }
                }
            }
        }
    }

    private static void registerTaxTypeForm() {
        if (taxTypeCount >= TAX_TYPES.length) {
            System.out.println("Tax type storage capacity reached.");
            return;
        }
        String[] v = new String[6];
        int step = 1;
        while (step <= 4) {
            if (step == 1) {
                System.out.println("\n--- STEP 1 OF 4: TAX TYPE IDENTIFICATION ---");
                v[0] = promptField("01 Tax Type ID [String, >=2]", v[0]);
                if (v[0] == null) { System.out.println("Cancelled."); return; }
                v[1] = promptField("02 Tax code [String, unique, >=2]", v[1]);
                if (v[1] == null) { System.out.println("Cancelled."); return; }
                String nav = promptNav(false);
                if ("CANCEL".equals(nav)) { System.out.println("Cancelled."); return; }
                step = 2;
            } else if (step == 2) {
                System.out.println("\n--- STEP 2 OF 4: TAX TYPE DETAILS ---");
                v[2] = promptField("03 Tax name [String, >=2]", v[2]);
                if (v[2] == null) { System.out.println("Cancelled."); return; }
                v[3] = promptField("04 Rate [BigDecimal, 0..100]", v[3]);
                if (v[3] == null) { System.out.println("Cancelled."); return; }
                String nav = promptNav(true);
                if ("CANCEL".equals(nav)) { System.out.println("Cancelled."); return; }
                step = "BACK".equals(nav) ? 1 : 3;
            } else if (step == 3) {
                System.out.println("\n--- STEP 3 OF 4: FREQUENCY & STATUS ---");
                v[4] = promptField("05 Filing frequency [MONTHLY|QUARTERLY|ANNUAL]", v[4]);
                if (v[4] == null) { System.out.println("Cancelled."); return; }
                v[5] = promptField("06 Active [boolean: YES or NO]", v[5]);
                if (v[5] == null) { System.out.println("Cancelled."); return; }
                String nav = promptNav(true);
                if ("CANCEL".equals(nav)) { System.out.println("Cancelled."); return; }
                step = "BACK".equals(nav) ? 2 : 4;
            } else {
                String[] labels = {"01 Tax Type ID", "02 Tax code", "03 Tax name", "04 Rate", "05 Frequency", "06 Active"};
                String action = reviewAndEdit(labels, v);
                if ("CANCEL".equals(action)) { System.out.println("Cancelled."); return; }
                if ("BACK".equals(action)) { step = 3; continue; }
                if ("SAVE".equals(action)) {
                    try {
                        TaxType tt = new TaxType(
                                v[0].trim(), v[1].trim().toUpperCase(), v[2].trim(),
                                parseRateStrict(v[3]), v[4].trim().toUpperCase(), parseYesNo(v[5])
                        );
                        tt.validate();
                        checkUniqueTaxCode(tt.getTaxCode());
                        TAX_TYPES[taxTypeCount++] = tt;
                        System.out.println("Saved Tax Type: " + tt.getDisplayName());
                        return;
                    } catch (ValidationException | DuplicateRecordException | NumberFormatException ex) {
                        System.out.println("Save failed: " + ex.getMessage());
                    }
                }
            }
        }
    }

    private static void createTaxObligationForm() {
        if (obligationCount >= OBLIGATIONS.length) {
            System.out.println("Obligation storage capacity reached.");
            return;
        }
        String[] v = new String[6];
        int step = 1;
        while (step <= 4) {
            if (step == 1) {
                System.out.println("\n--- STEP 1 OF 4: PREREQUISITES & ID ---");
                if (getActiveTaxpayerCount() == 0 && !handleMissingPrerequisite("No ACTIVE registered taxpayer found.", "INDIVIDUAL")) {
                    return;
                }
                if (getActiveTaxTypeCount() == 0 && !handleMissingPrerequisite("No ACTIVE tax type found.", "TAX_TYPE")) {
                    return;
                }
                v[0] = promptField("01 Obligation ID [String, >=3]", v[0]);
                if (v[0] == null) { System.out.println("Cancelled."); return; }
                v[1] = promptField("02 Taxpayer TIN [9 digits]", v[1]);
                if (v[1] == null) { System.out.println("Cancelled."); return; }
                v[2] = promptField("03 Tax Code [e.g. VAT]", v[2]);
                if (v[2] == null) { System.out.println("Cancelled."); return; }
                String nav = promptNav(false);
                if ("CANCEL".equals(nav)) { System.out.println("Cancelled."); return; }
                step = 2;
            } else if (step == 2 || step == 3) {
                System.out.println("\n--- STEP " + step + " OF 4: TAX PERIOD & DUE DATE ---");
                v[3] = promptField("04 Period start [LocalDate, YYYY-MM-DD]", v[3]);
                if (v[3] == null) { System.out.println("Cancelled."); return; }
                v[4] = promptField("05 Period end [LocalDate, YYYY-MM-DD]", v[4]);
                if (v[4] == null) { System.out.println("Cancelled."); return; }
                v[5] = promptField("06 Due date [LocalDate, YYYY-MM-DD]", v[5]);
                if (v[5] == null) { System.out.println("Cancelled."); return; }
                String nav = promptNav(true);
                if ("CANCEL".equals(nav)) { System.out.println("Cancelled."); return; }
                step = "BACK".equals(nav) ? step - 1 : step + 1;
            } else {
                String[] labels = {"01 Obligation ID", "02 Taxpayer TIN", "03 Tax Code", "04 Period start", "05 Period end", "06 Due date"};
                String action = reviewAndEdit(labels, v);
                if ("CANCEL".equals(action)) { System.out.println("Cancelled."); return; }
                if ("BACK".equals(action)) { step = 3; continue; }
                if ("SAVE".equals(action)) {
                    try {
                        RegisteredTaxpayer tp = findActiveTaxpayerByTin(v[1].trim());
                        TaxType tt = findActiveTaxTypeByCode(v[2].trim().toUpperCase());
                        LocalDate pStart = parseDateStrict(v[3]);
                        LocalDate pEnd = parseDateStrict(v[4]);
                        LocalDate due = parseDateStrict(v[5]);
                        if (pStart.isAfter(pEnd) || due.isBefore(pEnd)) {
                            throw new InvalidTaxPeriodException("Invalid tax period or due date precedes period end.");
                        }
                        for (int i = 0; i < obligationCount; i++) {
                            TaxObligation existing = OBLIGATIONS[i];
                            if (existing.getTaxpayer().getTin().equals(tp.getTin())
                                    && existing.getTaxType().getTaxCode().equals(tt.getTaxCode())
                                    && datesOverlap(existing.getPeriodStart(), existing.getPeriodEnd(), pStart, pEnd)) {
                                throw new DuplicateRecordException("Overlapping obligation exists for this taxpayer and tax type.");
                            }
                        }
                        TaxObligation ob = new TaxObligation(v[0].trim(), tp, tt, pStart, pEnd, due);
                        ob.validate();
                        OBLIGATIONS[obligationCount++] = ob;
                        System.out.println("Saved Tax Obligation: " + ob.getId());
                        return;
                    } catch (ValidationException | RecordNotFoundException | InvalidTaxPeriodException
                             | InvalidStatusTransitionException | DuplicateRecordException | DateTimeParseException ex) {
                        System.out.println("Save failed: " + ex.getMessage());
                    }
                }
            }
        }
    }

    private static void fileTaxDeclarationForm() {
        if (declarationCount >= DECLARATIONS.length) {
            System.out.println("Declaration storage capacity reached.");
            return;
        }
        String[] v = new String[6];
        int step = 1;
        while (step <= 4) {
            if (step == 1) {
                System.out.println("\n--- STEP 1 OF 4: OBLIGATION & DECLARATION ID ---");
                if (obligationCount == 0 && !handleMissingPrerequisite("No tax obligation found.", "OBLIGATION")) {
                    return;
                }
                v[0] = promptField("01 Declaration ID [String, unique, >=3]", v[0]);
                if (v[0] == null) { System.out.println("Cancelled."); return; }
                v[1] = promptField("02 Obligation ID [existing]", v[1]);
                if (v[1] == null) { System.out.println("Cancelled."); return; }
                v[2] = promptField("03 Filing date [LocalDate, YYYY-MM-DD]", v[2]);
                if (v[2] == null) { System.out.println("Cancelled."); return; }
                String nav = promptNav(false);
                if ("CANCEL".equals(nav)) { System.out.println("Cancelled."); return; }
                step = 2;
            } else if (step == 2) {
                System.out.println("\n--- STEP 2 OF 4: TAXABLE & DECLARED TAX AMOUNTS ---");
                v[3] = promptField("04 Taxable amount [BigDecimal, >=0]", v[3]);
                if (v[3] == null) { System.out.println("Cancelled."); return; }
                v[4] = promptField("05 Declared tax [BigDecimal, >=0]", v[4]);
                if (v[4] == null) { System.out.println("Cancelled."); return; }
                String nav = promptNav(true);
                if ("CANCEL".equals(nav)) { System.out.println("Cancelled."); return; }
                step = "BACK".equals(nav) ? 1 : 3;
            } else if (step == 3) {
                System.out.println("\n--- STEP 3 OF 4: TAX CALCULATION CHECK ---");
                try {
                    TaxObligation ob = findObligationById(v[1].trim());
                    LocalDate fDate = parseDateStrict(v[2]);
                    BigDecimal taxable = parseMoneyStrict(v[3]);
                    BigDecimal declared = parseMoneyStrict(v[4]);
                    BigDecimal expected = calculateExpectedTax(taxable, ob.getTaxType().getRate());
                    System.out.println("Tax rate: " + ob.getTaxType().getRate() + "% | Expected tax: " + expected);
                    if (declared.subtract(expected).abs().compareTo(TAX_TOLERANCE) > 0) {
                        throw new InvalidTaxCalculationException("Declared tax (" + declared + ") differs from expected (" + expected + ").");
                    }
                    v[5] = fDate.isAfter(ob.getDueDate()) ? "LATE" : "SUBMITTED";
                    System.out.println("Computed status: " + v[5]);
                } catch (Exception ex) {
                    System.out.println("Calculation check warning/error: " + ex.getMessage());
                }
                v[5] = promptField("06 Status [SUBMITTED|LATE|ASSESSED|REJECTED]", v[5]);
                if (v[5] == null) { System.out.println("Cancelled."); return; }
                String nav = promptNav(true);
                if ("CANCEL".equals(nav)) { System.out.println("Cancelled."); return; }
                step = "BACK".equals(nav) ? 2 : 4;
            } else {
                String[] labels = {"01 Declaration ID", "02 Obligation ID", "03 Filing date", "04 Taxable amount", "05 Declared tax", "06 Status"};
                String action = reviewAndEdit(labels, v);
                if ("CANCEL".equals(action)) { System.out.println("Cancelled."); return; }
                if ("BACK".equals(action)) { step = 3; continue; }
                if ("SAVE".equals(action)) {
                    try {
                        checkUniqueDeclarationId(v[0].trim());
                        TaxObligation ob = findObligationById(v[1].trim());
                        LocalDate fDate = parseDateStrict(v[2]);
                        BigDecimal taxable = parseMoneyStrict(v[3]);
                        BigDecimal declared = parseMoneyStrict(v[4]);
                        String status = v[5].trim().toUpperCase();

                        for (int i = 0; i < declarationCount; i++) {
                            if (DECLARATIONS[i].getObligation().getObligationId().equals(ob.getObligationId())
                                    && DECLARATIONS[i].isActive()) {
                                throw new DuplicateRecordException("An active declaration already exists for obligation " + ob.getId());
                            }
                        }
                        BigDecimal expected = calculateExpectedTax(taxable, ob.getTaxType().getRate());
                        if (!"REJECTED".equals(status) && declared.subtract(expected).abs().compareTo(TAX_TOLERANCE) > 0) {
                            throw new InvalidTaxCalculationException("Declared tax must match expected tax (" + expected + ") within 0.01.");
                        }
                        if (fDate.isAfter(ob.getDueDate()) && "SUBMITTED".equals(status)) {
                            status = "LATE";
                        }

                        TaxDeclaration decl = new TaxDeclaration(v[0].trim(), ob, fDate, taxable, declared, status);
                        decl.validate();
                        DECLARATIONS[declarationCount++] = decl;
                        System.out.println("Filed Tax Declaration: " + decl.getId() + " [" + decl.getStatus() + "]");
                        return;
                    } catch (Exception ex) {
                        System.out.println("Save failed: " + ex.getMessage());
                    }
                }
            }
        }
    }

    private static void assessDeclarationForm() {
        if (assessmentCount >= ASSESSMENTS.length) {
            System.out.println("Assessment storage capacity reached.");
            return;
        }
        String[] v = new String[6];
        int step = 1;
        while (step <= 4) {
            if (step == 1) {
                System.out.println("\n--- STEP 1 OF 4: ASSESSMENT & DECLARATION ---");
                if (declarationCount == 0) {
                    System.out.println("No declarations available.");
                    return;
                }
                v[0] = promptField("01 Assessment ID [String, >=3]", v[0]);
                if (v[0] == null) { System.out.println("Cancelled."); return; }
                v[1] = promptField("02 Declaration ID [existing]", v[1]);
                if (v[1] == null) { System.out.println("Cancelled."); return; }
                String nav = promptNav(false);
                if ("CANCEL".equals(nav)) { System.out.println("Cancelled."); return; }
                step = 2;
            } else if (step == 2) {
                System.out.println("\n--- STEP 2 OF 4: ASSESSED TAX & ADJUSTMENT ---");
                v[2] = promptField("03 Assessed tax [BigDecimal, >=0]", v[2]);
                if (v[2] == null) { System.out.println("Cancelled."); return; }
                v[3] = promptField("04 Adjustment amount [BigDecimal]", v[3]);
                if (v[3] == null) { System.out.println("Cancelled."); return; }
                String nav = promptNav(true);
                if ("CANCEL".equals(nav)) { System.out.println("Cancelled."); return; }
                step = "BACK".equals(nav) ? 1 : 3;
            } else if (step == 3) {
                System.out.println("\n--- STEP 3 OF 4: DATE & STATUS ---");
                v[4] = promptField("05 Assessment date [LocalDate, YYYY-MM-DD]", v[4]);
                if (v[4] == null) { System.out.println("Cancelled."); return; }
                v[5] = promptField("06 Status [DRAFT|CONFIRMED|CANCELLED]", v[5]);
                if (v[5] == null) { System.out.println("Cancelled."); return; }
                String nav = promptNav(true);
                if ("CANCEL".equals(nav)) { System.out.println("Cancelled."); return; }
                step = "BACK".equals(nav) ? 2 : 4;
            } else {
                String[] labels = {"01 Assessment ID", "02 Declaration ID", "03 Assessed tax", "04 Adjustment", "05 Assessment date", "06 Status"};
                String action = reviewAndEdit(labels, v);
                if ("CANCEL".equals(action)) { System.out.println("Cancelled."); return; }
                if ("BACK".equals(action)) { step = 3; continue; }
                if ("SAVE".equals(action)) {
                    try {
                        checkUniqueAssessmentId(v[0].trim());
                        TaxDeclaration decl = findDeclarationById(v[1].trim());
                        if ("REJECTED".equalsIgnoreCase(decl.getStatus())) {
                            throw new InvalidStatusTransitionException("Cannot assess a REJECTED declaration.");
                        }
                        BigDecimal base = parseMoneyStrict(v[2]);
                        BigDecimal adj = parseSignedMoneyStrict(v[3]);
                        LocalDate aDate = parseDateStrict(v[4]);
                        String status = v[5].trim().toUpperCase();

                        TaxAssessment asm = new TaxAssessment(v[0].trim(), decl, base, adj, aDate, status);
                        asm.validate();
                        ASSESSMENTS[assessmentCount++] = asm;
                        if (!"CANCELLED".equals(status)) {
                            decl.setStatus("ASSESSED");
                        }
                        System.out.println("Saved Assessment: " + asm.getId() + " | Total: " + asm.getTotalAmount());
                        return;
                    } catch (Exception ex) {
                        System.out.println("Save failed: " + ex.getMessage());
                    }
                }
            }
        }
    }

    private static void confirmAssessmentAction() {
        System.out.print("Enter Assessment ID to confirm (or CANCEL): ");
        String id = SCANNER.nextLine().trim();
        if (id.equalsIgnoreCase("CANCEL")) {
            System.out.println("Action cancelled. Status unchanged.");
            return;
        }
        try {
            TaxAssessment asm = findAssessmentById(id);
            if ("CANCELLED".equals(asm.getStatus())) {
                throw new InvalidStatusTransitionException("Cannot confirm a CANCELLED assessment.");
            }
            if ("CONFIRMED".equals(asm.getStatus())) {
                throw new InvalidStatusTransitionException("Assessment is already CONFIRMED.");
            }
            asm.setStatus("CONFIRMED");
            asm.validate();
            System.out.println("Assessment " + asm.getId() + " is now CONFIRMED.");
        } catch (Exception ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }

    private static void recordTaxPaymentForm() {
        if (paymentCount >= PAYMENTS.length) {
            System.out.println("Payment storage capacity reached.");
            return;
        }
        String[] v = new String[6];
        int step = 1;
        while (step <= 4) {
            if (step == 1) {
                System.out.println("\n--- STEP 1 OF 4: PAYMENT & CONFIRMED ASSESSMENT ---");
                v[0] = promptField("01 Payment ID [String, >=3]", v[0]);
                if (v[0] == null) { System.out.println("Payment cancelled. No record or balance changed."); return; }
                v[1] = promptField("02 Assessment ID [CONFIRMED]", v[1]);
                if (v[1] == null) { System.out.println("Payment cancelled. No record or balance changed."); return; }
                v[2] = promptField("03 Payment reference [String, unique, >=3]", v[2]);
                if (v[2] == null) { System.out.println("Payment cancelled. No record or balance changed."); return; }
                String nav = promptNav(false);
                if ("CANCEL".equals(nav)) { System.out.println("Payment cancelled. No record or balance changed."); return; }
                step = 2;
            } else if (step == 2) {
                System.out.println("\n--- STEP 2 OF 4: AMOUNT & METHOD ---");
                v[3] = promptField("04 Amount [BigDecimal, >0 and <= balance]", v[3]);
                if (v[3] == null) { System.out.println("Payment cancelled. No record or balance changed."); return; }
                v[4] = promptField("05 Payment date [LocalDate, YYYY-MM-DD]", v[4]);
                if (v[4] == null) { System.out.println("Payment cancelled. No record or balance changed."); return; }
                v[5] = promptField("06 Payment method [CASH|MOBILE_MONEY|BANK]", v[5]);
                if (v[5] == null) { System.out.println("Payment cancelled. No record or balance changed."); return; }
                String nav = promptNav(true);
                if ("CANCEL".equals(nav)) { System.out.println("Payment cancelled. No record or balance changed."); return; }
                step = "BACK".equals(nav) ? 1 : 3;
            } else if (step == 3) {
                System.out.println("\n--- STEP 3 OF 4: BALANCE VERIFICATION ---");
                try {
                    TaxAssessment asm = findAssessmentById(v[1].trim());
                    BigDecimal bal = computeAssessmentBalance(asm);
                    System.out.println("Current outstanding balance for assessment " + asm.getId() + ": " + bal);
                } catch (Exception ex) {
                    System.out.println("Check note: " + ex.getMessage());
                }
                String nav = promptNav(true);
                if ("CANCEL".equals(nav)) { System.out.println("Payment cancelled. No record or balance changed."); return; }
                step = "BACK".equals(nav) ? 2 : 4;
            } else {
                String[] labels = {"01 Payment ID", "02 Assessment ID", "03 Reference", "04 Amount", "05 Payment date", "06 Method"};
                String action = reviewAndEdit(labels, v);
                if ("CANCEL".equals(action)) { System.out.println("Payment cancelled. No record or balance changed."); return; }
                if ("BACK".equals(action)) { step = 3; continue; }
                if ("SAVE".equals(action)) {
                    try {
                        TaxAssessment asm = findAssessmentById(v[1].trim());
                        if (!"CONFIRMED".equals(asm.getStatus())) {
                            throw new InvalidStatusTransitionException("Payments require a CONFIRMED assessment.");
                        }
                        checkUniquePaymentReference(v[2].trim());
                        BigDecimal amt = parseMoneyStrict(v[3]);
                        if (amt.compareTo(BigDecimal.ZERO) <= 0) {
                            throw new ValidationException("Payment amount must be greater than zero.");
                        }
                        BigDecimal balance = computeAssessmentBalance(asm);
                        if (amt.compareTo(balance) > 0) {
                            throw new OverpaymentException("Payment amount (" + amt + ") exceeds outstanding balance (" + balance + ").");
                        }
                        TaxPayment pmt = new TaxPayment(
                                v[0].trim(), asm, v[2].trim(), amt, parseDateStrict(v[4]), v[5].trim().toUpperCase()
                        );
                        pmt.validate();
                        PAYMENTS[paymentCount++] = pmt;
                        System.out.println("Recorded Payment: " + pmt.getId() + " | Remaining balance: " + computeAssessmentBalance(asm));
                        return;
                    } catch (Exception ex) {
                        System.out.println("Save failed: " + ex.getMessage());
                    }
                }
            }
        }
    }

    private static void calculateOrRecordPenaltyForm() {
        if (penaltyCount >= PENALTIES.length) {
            System.out.println("Penalty storage capacity reached.");
            return;
        }
        String[] v = new String[6];
        int step = 1;
        while (step <= 4) {
            if (step == 1) {
                System.out.println("\n--- STEP 1 OF 4: PENALTY & OBLIGATION ---");
                v[0] = promptField("01 Penalty ID [String, >=3]", v[0]);
                if (v[0] == null) { System.out.println("Cancelled."); return; }
                v[1] = promptField("02 Obligation ID [existing]", v[1]);
                if (v[1] == null) { System.out.println("Cancelled."); return; }
                v[2] = promptField("03 Penalty type [e.g. LATE_FILING]", v[2]);
                if (v[2] == null) { System.out.println("Cancelled."); return; }
                String nav = promptNav(false);
                if ("CANCEL".equals(nav)) { System.out.println("Cancelled."); return; }
                step = 2;
            } else if (step == 2) {
                System.out.println("\n--- STEP 2 OF 4: BASE & RATE ---");
                v[3] = promptField("04 Base amount [BigDecimal, >=0]", v[3]);
                if (v[3] == null) { System.out.println("Cancelled."); return; }
                if (v[4] == null) v[4] = DEFAULT_PENALTY_RATE.toString();
                v[4] = promptField("05 Penalty rate [BigDecimal, illustrative 5.00]", v[4]);
                if (v[4] == null) { System.out.println("Cancelled."); return; }
                String nav = promptNav(true);
                if ("CANCEL".equals(nav)) { System.out.println("Cancelled."); return; }
                step = "BACK".equals(nav) ? 1 : 3;
            } else if (step == 3) {
                System.out.println("\n--- STEP 3 OF 4: PENALTY CALCULATION ---");
                try {
                    BigDecimal base = parseMoneyStrict(v[3]);
                    BigDecimal rate = parseRateStrict(v[4]);
                    v[5] = calculatePenalty(base, rate).toString();
                    System.out.println("Calculated penalty amount: " + v[5]);
                } catch (Exception ex) {
                    System.out.println("Calculation error: " + ex.getMessage());
                }
                v[5] = promptField("06 Penalty amount [BigDecimal]", v[5]);
                if (v[5] == null) { System.out.println("Cancelled."); return; }
                String nav = promptNav(true);
                if ("CANCEL".equals(nav)) { System.out.println("Cancelled."); return; }
                step = "BACK".equals(nav) ? 2 : 4;
            } else {
                String[] labels = {"01 Penalty ID", "02 Obligation ID", "03 Penalty type", "04 Base amount", "05 Rate %", "06 Penalty amount"};
                String action = reviewAndEdit(labels, v);
                if ("CANCEL".equals(action)) { System.out.println("Cancelled."); return; }
                if ("BACK".equals(action)) { step = 3; continue; }
                if ("SAVE".equals(action)) {
                    try {
                        TaxObligation ob = findObligationById(v[1].trim());
                        String pType = v[2].trim().toUpperCase();
                        for (int i = 0; i < penaltyCount; i++) {
                            if (PENALTIES[i].getObligation().getObligationId().equals(ob.getObligationId())
                                    && PENALTIES[i].getPenaltyType().equalsIgnoreCase(pType)) {
                                throw new DuplicateRecordException("Penalty of type " + pType + " already exists for obligation " + ob.getId());
                            }
                        }
                        BigDecimal base = parseMoneyStrict(v[3]);
                        BigDecimal rate = parseRateStrict(v[4]);
                        BigDecimal expectedPen = calculatePenalty(base, rate);
                        BigDecimal amt = parseMoneyStrict(v[5]);
                        if (amt.compareTo(expectedPen) != 0) {
                            throw new InvalidTaxCalculationException("Penalty amount must equal calculated penalty (" + expectedPen + ").");
                        }
                        Penalty pen = new Penalty(v[0].trim(), ob, pType, base, rate, amt);
                        pen.validate();
                        PENALTIES[penaltyCount++] = pen;
                        System.out.println("Recorded Penalty: " + pen.getId() + " | Amount: " + pen.getPenaltyAmount());
                        return;
                    } catch (Exception ex) {
                        System.out.println("Save failed: " + ex.getMessage());
                    }
                }
            }
        }
    }

    private static void requestOrApproveRefundForm() {
        if (refundCount >= REFUNDS.length) {
            System.out.println("Refund storage capacity reached.");
            return;
        }
        String[] v = new String[6];
        int step = 1;
        while (step <= 4) {
            if (step == 1) {
                System.out.println("\n--- STEP 1 OF 4: REFUND REQUEST & ASSESSMENT ---");
                v[0] = promptField("01 Refund ID [String, >=3]", v[0]);
                if (v[0] == null) { System.out.println("Refund cancelled. Nothing saved."); return; }
                v[1] = promptField("02 Taxpayer TIN [9 digits]", v[1]);
                if (v[1] == null) { System.out.println("Refund cancelled. Nothing saved."); return; }
                v[2] = promptField("03 Assessment ID [existing]", v[2]);
                if (v[2] == null) { System.out.println("Refund cancelled. Nothing saved."); return; }
                String nav = promptNav(false);
                if ("CANCEL".equals(nav)) { System.out.println("Refund cancelled. Nothing saved."); return; }
                step = 2;
            } else if (step == 2) {
                System.out.println("\n--- STEP 2 OF 4: AMOUNT, DATE & STATUS ---");
                v[3] = promptField("04 Requested amount [BigDecimal, >0]", v[3]);
                if (v[3] == null) { System.out.println("Refund cancelled. Nothing saved."); return; }
                v[4] = promptField("05 Request date [LocalDate, YYYY-MM-DD]", v[4]);
                if (v[4] == null) { System.out.println("Refund cancelled. Nothing saved."); return; }
                v[5] = promptField("06 Status [PENDING|APPROVED|REJECTED]", v[5]);
                if (v[5] == null) { System.out.println("Refund cancelled. Nothing saved."); return; }
                String nav = promptNav(true);
                if ("CANCEL".equals(nav)) { System.out.println("Refund cancelled. Nothing saved."); return; }
                step = "BACK".equals(nav) ? 1 : 3;
            } else if (step == 3) {
                System.out.println("\n--- STEP 3 OF 4: OVERPAYMENT CHECK ---");
                try {
                    TaxAssessment asm = findAssessmentById(v[2].trim());
                    BigDecimal overpayment = computeOverpayment(asm);
                    System.out.println("Verified overpayment on assessment " + asm.getId() + ": " + overpayment);
                } catch (Exception ex) {
                    System.out.println("Check note: " + ex.getMessage());
                }
                String nav = promptNav(true);
                if ("CANCEL".equals(nav)) { System.out.println("Refund cancelled. Nothing saved."); return; }
                step = "BACK".equals(nav) ? 2 : 4;
            } else {
                String[] labels = {"01 Refund ID", "02 Taxpayer TIN", "03 Assessment ID", "04 Requested amount", "05 Request date", "06 Status"};
                String action = reviewAndEdit(labels, v);
                if ("CANCEL".equals(action)) { System.out.println("Refund cancelled. Nothing saved."); return; }
                if ("BACK".equals(action)) { step = 3; continue; }
                if ("SAVE".equals(action)) {
                    try {
                        RegisteredTaxpayer tp = findTaxpayerByTin(v[1].trim());
                        TaxAssessment asm = findAssessmentById(v[2].trim());
                        BigDecimal reqAmt = parseMoneyStrict(v[3]);
                        LocalDate rDate = parseDateStrict(v[4]);
                        String status = v[5].trim().toUpperCase();

                        BigDecimal overpayment = computeOverpayment(asm);
                        if (overpayment.compareTo(BigDecimal.ZERO) <= 0) {
                            throw new OverpaymentException("No verified overpayment exists for assessment " + asm.getId());
                        }
                        if (reqAmt.compareTo(overpayment) > 0) {
                            throw new OverpaymentException("Requested refund (" + reqAmt + ") exceeds overpayment (" + overpayment + ").");
                        }
                        if ("PENDING".equals(status)) {
                            for (int i = 0; i < refundCount; i++) {
                                if (REFUNDS[i].getAssessment().getAssessmentId().equals(asm.getAssessmentId())
                                        && "PENDING".equalsIgnoreCase(REFUNDS[i].getStatus())) {
                                    throw new DuplicateRecordException("Duplicate PENDING refund already exists for assessment " + asm.getId());
                                }
                            }
                        }
                        if ("APPROVED".equals(status)) {
                            System.out.print("Enter approving Revenue Officer Staff Number: ");
                            String staffNo = SCANNER.nextLine().trim();
                            RevenueOfficer officer = findOfficerByStaffNo(staffNo);
                            if (!officer.isActive()) {
                                throw new UnauthorizedApprovalException("Revenue officer " + staffNo + " is not active.");
                            }
                            if (reqAmt.compareTo(officer.getApprovalLimit()) > 0) {
                                throw new UnauthorizedApprovalException("Refund amount exceeds officer approval limit (" + officer.getApprovalLimit() + ").");
                            }
                        }

                        TaxRefund ref = new TaxRefund(v[0].trim(), tp, asm, reqAmt, rDate, status);
                        ref.validate();
                        REFUNDS[refundCount++] = ref;
                        System.out.println("Saved Refund: " + ref.getId() + " [" + ref.getStatus() + "]");
                        return;
                    } catch (Exception ex) {
                        System.out.println("Save failed: " + ex.getMessage());
                    }
                }
            }
        }
    }

    private static void requestOrIssueTaxClearanceForm() {
        if (clearanceCount >= CLEARANCES.length) {
            System.out.println("Clearance storage capacity reached.");
            return;
        }
        String[] v = new String[6];
        int step = 1;
        while (step <= 4) {
            if (step == 1) {
                System.out.println("\n--- STEP 1 OF 4: CLEARANCE ID & TAXPAYER ---");
                v[0] = promptField("01 Clearance ID [String, >=3]", v[0]);
                if (v[0] == null) { System.out.println("Cancelled."); return; }
                v[1] = promptField("02 Taxpayer TIN [9 digits]", v[1]);
                if (v[1] == null) { System.out.println("Cancelled."); return; }
                String nav = promptNav(false);
                if ("CANCEL".equals(nav)) { System.out.println("Cancelled."); return; }
                step = 2;
            } else if (step == 2) {
                System.out.println("\n--- STEP 2 OF 4: DATES & STATUS ---");
                v[2] = promptField("03 Request date [LocalDate, YYYY-MM-DD]", v[2]);
                if (v[2] == null) { System.out.println("Cancelled."); return; }
                v[3] = promptField("04 Expiry date [LocalDate, after request date]", v[3]);
                if (v[3] == null) { System.out.println("Cancelled."); return; }
                v[4] = promptField("05 Status [APPROVED|REJECTED|PENDING]", v[4]);
                if (v[4] == null) { System.out.println("Cancelled."); return; }
                String nav = promptNav(true);
                if ("CANCEL".equals(nav)) { System.out.println("Cancelled."); return; }
                step = "BACK".equals(nav) ? 1 : 3;
            } else if (step == 3) {
                System.out.println("\n--- STEP 3 OF 4: APPROVING OFFICER ---");
                v[5] = promptField("06 Approving officer staff no (or NONE)", v[5]);
                if (v[5] == null) { System.out.println("Cancelled."); return; }
                String nav = promptNav(true);
                if ("CANCEL".equals(nav)) { System.out.println("Cancelled."); return; }
                step = "BACK".equals(nav) ? 2 : 4;
            } else {
                String[] labels = {"01 Clearance ID", "02 Taxpayer TIN", "03 Request date", "04 Expiry date", "05 Status", "06 Officer staff no"};
                String action = reviewAndEdit(labels, v);
                if ("CANCEL".equals(action)) { System.out.println("Cancelled."); return; }
                if ("BACK".equals(action)) { step = 3; continue; }
                if ("SAVE".equals(action)) {
                    try {
                        RegisteredTaxpayer tp = findTaxpayerByTin(v[1].trim());
                        LocalDate reqDate = parseDateStrict(v[2]);
                        LocalDate expDate = parseDateStrict(v[3]);
                        String status = v[4].trim().toUpperCase();
                        RevenueOfficer officer = null;
                        if (v[5] != null && !v[5].trim().equalsIgnoreCase("NONE") && !v[5].trim().isEmpty()) {
                            officer = findOfficerByStaffNo(v[5].trim());
                        }

                        if ("APPROVED".equals(status)) {
                            if (!tp.isActive()) {
                                throw new UnauthorizedApprovalException("Taxpayer is not ACTIVE.");
                            }
                            if (!expDate.isAfter(reqDate)) {
                                throw new ValidationException("Expiry date must be after request date.");
                            }
                            if (officer == null || !officer.isActive()) {
                                throw new UnauthorizedApprovalException("Active revenue officer required to approve clearance.");
                            }
                            if (hasOverdueOrUnpaidObligations(tp)) {
                                throw new UnauthorizedApprovalException("Taxpayer has overdue or unpaid obligations.");
                            }
                            if (hasUnresolvedDeclarations(tp)) {
                                throw new UnauthorizedApprovalException("Taxpayer has unresolved declarations.");
                            }
                        }

                        TaxClearance clr = new TaxClearance(v[0].trim(), tp, reqDate, expDate, status, officer);
                        clr.validate();
                        CLEARANCES[clearanceCount++] = clr;
                        System.out.println("Saved Tax Clearance: " + clr.getId() + " [" + clr.getStatus() + "]");
                        return;
                    } catch (Exception ex) {
                        System.out.println("Save failed: " + ex.getMessage());
                    }
                }
            }
        }
    }

    private static void viewAllRecords() {
        System.out.println("\n--- ALL REGISTERED RECORDS ---");
        for (int i = 0; i < individualCount; i++) INDIVIDUALS[i].printDetails();
        for (int i = 0; i < corporateCount; i++) CORPORATES[i].printDetails();
        for (int i = 0; i < officerCount; i++) OFFICERS[i].printDetails();
        for (int i = 0; i < taxTypeCount; i++) TAX_TYPES[i].printDetails();
        for (int i = 0; i < obligationCount; i++) OBLIGATIONS[i].printDetails();
        for (int i = 0; i < declarationCount; i++) DECLARATIONS[i].printDetails();
        for (int i = 0; i < assessmentCount; i++) ASSESSMENTS[i].printDetails();
        for (int i = 0; i < paymentCount; i++) PAYMENTS[i].printDetails();
        for (int i = 0; i < penaltyCount; i++) PENALTIES[i].printDetails();
        for (int i = 0; i < refundCount; i++) REFUNDS[i].printDetails();
        for (int i = 0; i < clearanceCount; i++) CLEARANCES[i].printDetails();
    }

    private static void viewDeclarationHistory() {
        System.out.println("\n--- DECLARATION HISTORY ---");
        for (int i = 0; i < declarationCount; i++) {
            DECLARATIONS[i].printDetails();
        }
    }

    private static void viewAssessmentHistory() {
        System.out.println("\n--- ASSESSMENT HISTORY ---");
        for (int i = 0; i < assessmentCount; i++) {
            ASSESSMENTS[i].printDetails();
        }
    }

    private static void searchRecordByIdOrTin() {
        System.out.print("Enter ID or TIN to search: ");
        String q = SCANNER.nextLine().trim();
        boolean found = false;
        for (int i = 0; i < individualCount; i++) {
            if (INDIVIDUALS[i].getId().equalsIgnoreCase(q) || INDIVIDUALS[i].getTin().equals(q)) {
                INDIVIDUALS[i].printDetails(); found = true;
            }
        }
        for (int i = 0; i < corporateCount; i++) {
            if (CORPORATES[i].getId().equalsIgnoreCase(q) || CORPORATES[i].getTin().equals(q)) {
                CORPORATES[i].printDetails(); found = true;
            }
        }
        for (int i = 0; i < officerCount; i++) {
            if (OFFICERS[i].getId().equalsIgnoreCase(q) || OFFICERS[i].getStaffNumber().equalsIgnoreCase(q)) {
                OFFICERS[i].printDetails(); found = true;
            }
        }
        for (int i = 0; i < taxTypeCount; i++) {
            if (TAX_TYPES[i].getId().equalsIgnoreCase(q) || TAX_TYPES[i].getTaxCode().equalsIgnoreCase(q)) {
                TAX_TYPES[i].printDetails(); found = true;
            }
        }
        for (int i = 0; i < obligationCount; i++) {
            if (OBLIGATIONS[i].getId().equalsIgnoreCase(q)) { OBLIGATIONS[i].printDetails(); found = true; }
        }
        for (int i = 0; i < declarationCount; i++) {
            if (DECLARATIONS[i].getId().equalsIgnoreCase(q)) { DECLARATIONS[i].printDetails(); found = true; }
        }
        for (int i = 0; i < assessmentCount; i++) {
            if (ASSESSMENTS[i].getId().equalsIgnoreCase(q)) { ASSESSMENTS[i].printDetails(); found = true; }
        }
        for (int i = 0; i < paymentCount; i++) {
            if (PAYMENTS[i].getId().equalsIgnoreCase(q)) { PAYMENTS[i].printDetails(); found = true; }
        }
        for (int i = 0; i < penaltyCount; i++) {
            if (PENALTIES[i].getId().equalsIgnoreCase(q)) { PENALTIES[i].printDetails(); found = true; }
        }
        for (int i = 0; i < refundCount; i++) {
            if (REFUNDS[i].getId().equalsIgnoreCase(q)) { REFUNDS[i].printDetails(); found = true; }
        }
        for (int i = 0; i < clearanceCount; i++) {
            if (CLEARANCES[i].getId().equalsIgnoreCase(q)) { CLEARANCES[i].printDetails(); found = true; }
        }
        if (!found) {
            System.out.println("No record found matching: " + q);
        }
    }

    private static void updateEligibleRecord() {
        System.out.print("Enter Taxpayer TIN to update status/email/phone (or CANCEL): ");
        String tin = SCANNER.nextLine().trim();
        if (tin.equalsIgnoreCase("CANCEL")) {
            System.out.println("Update cancelled.");
            return;
        }
        try {
            RegisteredTaxpayer tp = findTaxpayerByTin(tin);
            String oldEmail = tp.getEmail();
            String oldPhone = tp.getPhoneNumber();
            String oldStatus = tp.getTaxpayerStatus();

            System.out.print("New email (blank to keep '" + oldEmail + "'): ");
            String email = SCANNER.nextLine().trim();
            if (!email.isEmpty()) tp.setEmail(email);

            System.out.print("New phone (blank to keep '" + oldPhone + "'): ");
            String phone = SCANNER.nextLine().trim();
            if (!phone.isEmpty()) tp.setPhoneNumber(phone);

            System.out.print("New status ACTIVE/SUSPENDED/INACTIVE (blank to keep '" + oldStatus + "'): ");
            String status = SCANNER.nextLine().trim().toUpperCase();
            if (!status.isEmpty()) tp.setTaxpayerStatus(status);

            tp.validate();
            System.out.println("Updated record: " + tp.getSummary());
        } catch (Exception ex) {
            System.out.println("Update failed: " + ex.getMessage());
        }
    }

    private static void viewTaxpayerStatement() {
        System.out.print("Enter Taxpayer TIN: ");
        String tin = SCANNER.nextLine().trim();
        try {
            RegisteredTaxpayer tp = findTaxpayerByTin(tin);
            System.out.println("\n=== TAXPAYER STATEMENT ===");
            tp.printDetails();
            for (int i = 0; i < obligationCount; i++) {
                if (OBLIGATIONS[i].getTaxpayer().getTin().equals(tin)) {
                    System.out.println("Obligation: " + OBLIGATIONS[i].getSummary());
                }
            }
            for (int i = 0; i < assessmentCount; i++) {
                if (ASSESSMENTS[i].getDeclaration().getObligation().getTaxpayer().getTin().equals(tin)) {
                    TaxAssessment a = ASSESSMENTS[i];
                    System.out.println("  Assessment: " + a.getSummary() + " | Balance: " + computeAssessmentBalance(a));
                }
            }
        } catch (RecordNotFoundException ex) {
            System.out.println(ex.getMessage());
        }
    }

    private static void viewOutstandingBalances() {
        System.out.println("\n=== OUTSTANDING BALANCES ===");
        BigDecimal totalOutstanding = BigDecimal.ZERO;
        for (int i = 0; i < assessmentCount; i++) {
            TaxAssessment a = ASSESSMENTS[i];
            if ("CONFIRMED".equals(a.getStatus())) {
                BigDecimal bal = computeAssessmentBalance(a);
                if (bal.compareTo(BigDecimal.ZERO) > 0) {
                    System.out.println(a.getId() + " | Taxpayer TIN: " + a.getDeclaration().getObligation().getTaxpayer().getTin()
                            + " | Balance: " + bal);
                    totalOutstanding = totalOutstanding.add(bal);
                }
            }
        }
        System.out.println("Total Outstanding Balance: " + totalOutstanding);
    }

    private static void viewTaxReports() {
        BigDecimal totalAssessed = BigDecimal.ZERO;
        BigDecimal totalPaid = BigDecimal.ZERO;
        BigDecimal totalPenalties = BigDecimal.ZERO;
        for (int i = 0; i < assessmentCount; i++) {
            if (!"CANCELLED".equals(ASSESSMENTS[i].getStatus())) {
                totalAssessed = totalAssessed.add(ASSESSMENTS[i].getTotalAmount());
            }
        }
        for (int i = 0; i < paymentCount; i++) {
            totalPaid = totalPaid.add(PAYMENTS[i].getAmount());
        }
        for (int i = 0; i < penaltyCount; i++) {
            totalPenalties = totalPenalties.add(PENALTIES[i].getPenaltyAmount());
        }
        System.out.println("\n=== TAX SUMMARY REPORT ===");
        System.out.println("Taxpayers: " + (individualCount + corporateCount)
                + " (Individuals: " + individualCount + ", Corporates: " + corporateCount + ")");
        System.out.println("Total Assessed: " + totalAssessed);
        System.out.println("Total Paid: " + totalPaid);
        System.out.println("Total Penalties: " + totalPenalties);
    }

    private static void demonstratePolymorphism() {
        System.out.println("\n=== POLYMORPHISM DEMONSTRATION ===");
        int pSize = individualCount + corporateCount + officerCount;
        TaxParty[] parties = new TaxParty[pSize];
        int idx = 0;
        for (int i = 0; i < individualCount; i++) parties[idx++] = INDIVIDUALS[i];
        for (int i = 0; i < corporateCount; i++) parties[idx++] = CORPORATES[i];
        for (int i = 0; i < officerCount; i++) parties[idx++] = OFFICERS[i];

        System.out.println("-- TaxParty[] polymorphic calls --");
        for (int i = 0; i < parties.length; i++) {
            TaxParty tp = parties[i];
            System.out.println("ID: " + tp.getId() + " | Display: " + tp.getDisplayName()
                    + " | Active: " + tp.isActive() + " | Summary: " + tp.getSummary());
        }

        int idSize = pSize + obligationCount + paymentCount + clearanceCount;
        Identifiable[] identifiables = new Identifiable[idSize];
        int k = 0;
        for (int i = 0; i < parties.length; i++) identifiables[k++] = parties[i];
        for (int i = 0; i < obligationCount; i++) identifiables[k++] = OBLIGATIONS[i];
        for (int i = 0; i < paymentCount; i++) identifiables[k++] = PAYMENTS[i];
        for (int i = 0; i < clearanceCount; i++) identifiables[k++] = CLEARANCES[i];

        System.out.println("-- Identifiable[] polymorphic calls --");
        for (int i = 0; i < identifiables.length; i++) {
            Identifiable item = identifiables[i];
            System.out.println("[" + item.getClass().getSimpleName() + "] "
                    + item.getId() + " -> " + item.getDisplayName() + " (active=" + item.isActive() + ")");
        }
    }

    public static BigDecimal calculateExpectedTax(BigDecimal taxableAmount, BigDecimal rate) {
        return taxableAmount.multiply(rate).divide(HUNDRED, 2, RoundingMode.HALF_UP);
    }

    public static BigDecimal calculatePenalty(BigDecimal baseAmount, BigDecimal penaltyRate) {
        return baseAmount.multiply(penaltyRate).divide(HUNDRED, 2, RoundingMode.HALF_UP);
    }

    private static BigDecimal computeAssessmentBalance(TaxAssessment asm) {
        BigDecimal total = asm.getTotalAmount();
        BigDecimal paid = BigDecimal.ZERO;
        for (int i = 0; i < paymentCount; i++) {
            if (PAYMENTS[i].getAssessment().getAssessmentId().equals(asm.getAssessmentId())) {
                paid = paid.add(PAYMENTS[i].getAmount());
            }
        }
        BigDecimal penSum = BigDecimal.ZERO;
        String obId = asm.getDeclaration().getObligation().getObligationId();
        for (int i = 0; i < penaltyCount; i++) {
            if (PENALTIES[i].getObligation().getObligationId().equals(obId)) {
                penSum = penSum.add(PENALTIES[i].getPenaltyAmount());
            }
        }
        return total.add(penSum).subtract(paid);
    }

    private static BigDecimal computeOverpayment(TaxAssessment asm) {
        BigDecimal paid = BigDecimal.ZERO;
        for (int i = 0; i < paymentCount; i++) {
            if (PAYMENTS[i].getAssessment().getAssessmentId().equals(asm.getAssessmentId())) {
                paid = paid.add(PAYMENTS[i].getAmount());
            }
        }
        BigDecimal over = paid.subtract(asm.getTotalAmount());
        return over.compareTo(BigDecimal.ZERO) > 0 ? over : BigDecimal.ZERO;
    }

    private static boolean hasOverdueOrUnpaidObligations(RegisteredTaxpayer tp) {
        for (int i = 0; i < obligationCount; i++) {
            TaxObligation ob = OBLIGATIONS[i];
            if (ob.getTaxpayer().getTin().equals(tp.getTin())) {
                if (ob.getDueDate().isBefore(LocalDate.now())) {
                    return true;
                }
                for (int j = 0; j < assessmentCount; j++) {
                    TaxAssessment a = ASSESSMENTS[j];
                    if (a.getDeclaration().getObligation().getObligationId().equals(ob.getObligationId())
                            && !"CANCELLED".equals(a.getStatus())
                            && computeAssessmentBalance(a).compareTo(BigDecimal.ZERO) > 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private static boolean hasUnresolvedDeclarations(RegisteredTaxpayer tp) {
        for (int i = 0; i < declarationCount; i++) {
            TaxDeclaration d = DECLARATIONS[i];
            if (d.getObligation().getTaxpayer().getTin().equals(tp.getTin())
                    && ("SUBMITTED".equals(d.getStatus()) || "LATE".equals(d.getStatus()))) {
                return true;
            }
        }
        return false;
    }

    private static boolean handleMissingPrerequisite(String reason, String kind) {
        System.out.println("Prerequisite missing: " + reason);
        System.out.print("Register prerequisite now? [1] Register now  [0] Cancel: ");
        String ans = SCANNER.nextLine().trim();
        if (!"1".equals(ans)) {
            System.out.println("Operation cancelled.");
            return false;
        }
        if ("INDIVIDUAL".equals(kind)) registerIndividualTaxpayerForm();
        else if ("TAX_TYPE".equals(kind)) registerTaxTypeForm();
        else if ("OBLIGATION".equals(kind)) createTaxObligationForm();
        return true;
    }

    private static String promptField(String label, String currentValue) {
        while (true) {
            System.out.print(label + (currentValue != null ? " [" + currentValue + "]" : "") + " (or CANCEL): ");
            String input = SCANNER.nextLine().trim();
            if (input.equalsIgnoreCase("CANCEL")) return null;
            if (input.isEmpty() && currentValue != null) return currentValue;
            if (!input.isEmpty()) return input;
            System.out.println("Value cannot be blank.");
        }
    }

    private static String promptNav(boolean allowBack) {
        while (true) {
            System.out.print(allowBack ? "Command [NEXT / BACK / CANCEL]: " : "Command [NEXT / CANCEL]: ");
            String cmd = SCANNER.nextLine().trim().toUpperCase();
            if ("CANCEL".equals(cmd)) return "CANCEL";
            if (allowBack && "BACK".equals(cmd)) return "BACK";
            if ("NEXT".equals(cmd) || cmd.isEmpty()) return "NEXT";
            System.out.println("Invalid command.");
        }
    }

    private static String reviewAndEdit(String[] labels, String[] v) {
        while (true) {
            System.out.println("\n--- STEP 4 OF 4: REVIEW ALL FIELDS ---");
            for (int i = 0; i < labels.length; i++) {
                System.out.println((i + 1) + ". " + labels[i] + " = " + (v[i] == null ? "<empty>" : v[i]));
            }
            System.out.print("[1] SAVE   [2] EDIT FIELD   [BACK]   [0] CANCEL: ");
            String cmd = SCANNER.nextLine().trim().toUpperCase();
            if ("0".equals(cmd) || "CANCEL".equals(cmd)) return "CANCEL";
            if ("BACK".equals(cmd)) return "BACK";
            if ("1".equals(cmd) || "SAVE".equals(cmd)) return "SAVE";
            if ("2".equals(cmd)) {
                System.out.print("Enter field number (1-" + labels.length + "): ");
                try {
                    int idx = Integer.parseInt(SCANNER.nextLine().trim()) - 1;
                    if (idx >= 0 && idx < v.length) {
                        System.out.print("New value for " + labels[idx] + ": ");
                        String updated = SCANNER.nextLine().trim();
                        if (!updated.isEmpty()) v[idx] = updated;
                    } else {
                        System.out.println("Invalid field number.");
                    }
                } catch (NumberFormatException ex) {
                    System.out.println("Please enter a valid field number.");
                }
            } else {
                System.out.println("Invalid selection.");
            }
        }
    }

    private static LocalDate parseDateStrict(String raw) {
        if (raw == null || !raw.trim().matches("\\d{4}-\\d{2}-\\d{2}")) {
            throw new DateTimeParseException("Date must follow YYYY-MM-DD", raw == null ? "" : raw, 0);
        }
        return LocalDate.parse(raw.trim());
    }

    private static BigDecimal parseMoneyStrict(String raw) {
        BigDecimal bd = new BigDecimal(raw.trim());
        if (bd.compareTo(BigDecimal.ZERO) < 0 || bd.compareTo(MAX_MONEY) > 0 || bd.scale() > 2) {
            throw new NumberFormatException("Amount must be 0..999999999999.99 with at most 2 decimal places.");
        }
        return bd;
    }

    private static BigDecimal parseSignedMoneyStrict(String raw) {
        BigDecimal bd = new BigDecimal(raw.trim());
        if (bd.abs().compareTo(MAX_MONEY) > 0 || bd.scale() > 2) {
            throw new NumberFormatException("Adjustment must be within +-999999999999.99 with at most 2 decimals.");
        }
        return bd;
    }

    private static BigDecimal parseRateStrict(String raw) {
        BigDecimal bd = new BigDecimal(raw.trim());
        if (bd.compareTo(BigDecimal.ZERO) < 0 || bd.compareTo(HUNDRED) > 0 || bd.scale() > 2) {
            throw new NumberFormatException("Rate must be between 0 and 100 with at most 2 decimals.");
        }
        return bd;
    }

    private static boolean parseYesNo(String raw) {
        String s = raw.trim().toUpperCase();
        if ("YES".equals(s) || "TRUE".equals(s) || "Y".equals(s)) return true;
        if ("NO".equals(s) || "FALSE".equals(s) || "N".equals(s)) return false;
        throw new IllegalArgumentException("Expected YES or NO.");
    }

    private static boolean datesOverlap(LocalDate s1, LocalDate e1, LocalDate s2, LocalDate e2) {
        return !s1.isAfter(e2) && !s2.isAfter(e1);
    }

    private static int getActiveTaxpayerCount() {
        int c = 0;
        for (int i = 0; i < individualCount; i++) if (INDIVIDUALS[i].isActive()) c++;
        for (int i = 0; i < corporateCount; i++) if (CORPORATES[i].isActive()) c++;
        return c;
    }

    private static int getActiveTaxTypeCount() {
        int c = 0;
        for (int i = 0; i < taxTypeCount; i++) if (TAX_TYPES[i].isActive()) c++;
        return c;
    }

    private static void checkUniquePartyId(String id) throws DuplicateRecordException {
        for (int i = 0; i < individualCount; i++) if (INDIVIDUALS[i].getId().equalsIgnoreCase(id)) throw new DuplicateRecordException("Duplicate Party ID: " + id);
        for (int i = 0; i < corporateCount; i++) if (CORPORATES[i].getId().equalsIgnoreCase(id)) throw new DuplicateRecordException("Duplicate Party ID: " + id);
        for (int i = 0; i < officerCount; i++) if (OFFICERS[i].getId().equalsIgnoreCase(id)) throw new DuplicateRecordException("Duplicate Party ID: " + id);
    }

    private static void checkUniqueTin(String tin) throws DuplicateRecordException {
        for (int i = 0; i < individualCount; i++) if (INDIVIDUALS[i].getTin().equals(tin)) throw new DuplicateRecordException("Duplicate TIN: " + tin);
        for (int i = 0; i < corporateCount; i++) if (CORPORATES[i].getTin().equals(tin)) throw new DuplicateRecordException("Duplicate TIN: " + tin);
    }

    private static void checkUniqueNationalId(String nid) throws DuplicateRecordException {
        for (int i = 0; i < individualCount; i++) if (INDIVIDUALS[i].getNationalId().equals(nid)) throw new DuplicateRecordException("Duplicate National ID: " + nid);
    }

    private static void checkUniqueCompanyNo(String regNo) throws DuplicateRecordException {
        for (int i = 0; i < corporateCount; i++) if (CORPORATES[i].getCompanyRegistrationNo().equalsIgnoreCase(regNo)) throw new DuplicateRecordException("Duplicate Company Reg No: " + regNo);
    }

    private static void checkUniqueStaffNo(String staffNo) throws DuplicateRecordException {
        for (int i = 0; i < officerCount; i++) if (OFFICERS[i].getStaffNumber().equalsIgnoreCase(staffNo)) throw new DuplicateRecordException("Duplicate Staff Number: " + staffNo);
    }

    private static void checkUniqueTaxCode(String code) throws DuplicateRecordException {
        for (int i = 0; i < taxTypeCount; i++) if (TAX_TYPES[i].getTaxCode().equalsIgnoreCase(code)) throw new DuplicateRecordException("Duplicate Tax Code: " + code);
    }

    private static void checkUniqueDeclarationId(String id) throws DuplicateRecordException {
        for (int i = 0; i < declarationCount; i++) if (DECLARATIONS[i].getId().equalsIgnoreCase(id)) throw new DuplicateRecordException("Duplicate Declaration ID: " + id);
    }

    private static void checkUniqueAssessmentId(String id) throws DuplicateRecordException {
        for (int i = 0; i < assessmentCount; i++) if (ASSESSMENTS[i].getId().equalsIgnoreCase(id)) throw new DuplicateRecordException("Duplicate Assessment ID: " + id);
    }

    private static void checkUniquePaymentReference(String ref) throws DuplicateRecordException {
        for (int i = 0; i < paymentCount; i++) if (PAYMENTS[i].getPaymentReference().equalsIgnoreCase(ref)) throw new DuplicateRecordException("Duplicate Payment Reference: " + ref);
    }

    private static RegisteredTaxpayer findTaxpayerByTin(String tin) throws RecordNotFoundException {
        for (int i = 0; i < individualCount; i++) if (INDIVIDUALS[i].getTin().equals(tin)) return INDIVIDUALS[i];
        for (int i = 0; i < corporateCount; i++) if (CORPORATES[i].getTin().equals(tin)) return CORPORATES[i];
        throw new RecordNotFoundException("Taxpayer with TIN " + tin + " not found.");
    }

    private static RegisteredTaxpayer findActiveTaxpayerByTin(String tin) throws RecordNotFoundException, InvalidStatusTransitionException {
        RegisteredTaxpayer tp = findTaxpayerByTin(tin);
        if (!tp.isActive()) throw new InvalidStatusTransitionException("Taxpayer " + tin + " is not ACTIVE.");
        return tp;
    }

    private static TaxType findActiveTaxTypeByCode(String code) throws RecordNotFoundException, InvalidStatusTransitionException {
        for (int i = 0; i < taxTypeCount; i++) {
            if (TAX_TYPES[i].getTaxCode().equalsIgnoreCase(code)) {
                if (!TAX_TYPES[i].isActive()) throw new InvalidStatusTransitionException("TaxType " + code + " is inactive.");
                return TAX_TYPES[i];
            }
        }
        throw new RecordNotFoundException("TaxType with code " + code + " not found.");
    }

    private static TaxObligation findObligationById(String id) throws RecordNotFoundException {
        for (int i = 0; i < obligationCount; i++) if (OBLIGATIONS[i].getId().equalsIgnoreCase(id)) return OBLIGATIONS[i];
        throw new RecordNotFoundException("Obligation " + id + " not found.");
    }

    private static TaxDeclaration findDeclarationById(String id) throws RecordNotFoundException {
        for (int i = 0; i < declarationCount; i++) if (DECLARATIONS[i].getId().equalsIgnoreCase(id)) return DECLARATIONS[i];
        throw new RecordNotFoundException("Declaration " + id + " not found.");
    }

    private static TaxAssessment findAssessmentById(String id) throws RecordNotFoundException {
        for (int i = 0; i < assessmentCount; i++) if (ASSESSMENTS[i].getId().equalsIgnoreCase(id)) return ASSESSMENTS[i];
        throw new RecordNotFoundException("Assessment " + id + " not found.");
    }

    private static RevenueOfficer findOfficerByStaffNo(String staffNo) throws RecordNotFoundException {
        for (int i = 0; i < officerCount; i++) if (OFFICERS[i].getStaffNumber().equalsIgnoreCase(staffNo)) return OFFICERS[i];
        throw new RecordNotFoundException("Revenue Officer " + staffNo + " not found.");
    }
}