package com.hdfc.bank.models;

public class HomeLoan extends Loan{

    private String propertyAddress;


    public HomeLoan(int loanId, String customerName, double loanAmount, String propertyAddress) {
        super(loanId, customerName, loanAmount);
        this.propertyAddress = propertyAddress;
    }

    @Override
    public double calculateEMI() {
        double rate = 0.008;
        int n = 240;
        return (loanAmount * rate * Math.pow(1 + rate, n)) / (Math.pow(1 + rate, n) - 1);
    }

    @Override
    public void printDetails() {
        super.printDetails();
        System.out.println("Property Address: " + propertyAddress);
    }
    public void applyLoan() {
        System.out.println("Home Loan applied.");
    }
    public void applyLoan(double premium) {
        System.out.println("Home Loan applied with premium: " + premium);
    }
}
