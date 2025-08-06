package com.hdfc.bank.models;

public class PersonalLoan extends Loan{
    private String purpose;

    public PersonalLoan(String purpose) {
        this.purpose = purpose;
    }

    public PersonalLoan(int loanId, String customerName, double loanAmount, String purpose) {
        super(loanId, customerName, loanAmount);
        this.purpose = purpose;
    }

    @Override
    public double calculateEMI() {
        double rate = 0.015;
        int n = 240;
        return (loanAmount * rate * Math.pow(1 + rate, n)) / (Math.pow(1 + rate, n) - 1);
    }

    @Override
    public void printDetails() {
        super.printDetails();
        System.out.println("Purpose: " + purpose);
    }
    public void applyLoan() {
        System.out.println("Personal Loan applied.");
    }
    public void applyLoan(double premium) {
        System.out.println("Personal Loan applied with premium: " + premium);
    }

}
