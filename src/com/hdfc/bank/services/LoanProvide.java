package com.hdfc.bank.services;
import com.hdfc.bank.models.*;
public class LoanProvide {
    public void printDetails(Loan loan){
        loan.printDetails();
        double emi = loan.calculateEMI();
        System.out.println("EMI: " +String.format("%.2f",emi));

        if(loan instanceof HomeLoan){
            HomeLoan home=(HomeLoan)loan;
            home.applyLoan();
            home.applyLoan(12000.0);
        } else if (loan instanceof PersonalLoan) {
            PersonalLoan personal=(PersonalLoan) loan;
            personal.applyLoan();
            personal.applyLoan(1678048);
        }

    }
}
