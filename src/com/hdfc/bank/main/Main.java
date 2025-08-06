package com.hdfc.bank.main;

import com.hdfc.bank.models.HomeLoan;
import com.hdfc.bank.models.Loan;
import com.hdfc.bank.models.PersonalLoan;
import com.hdfc.bank.services.LoanProvide;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static <LoanService> void main(String[] args) {
        Loan l1 = new HomeLoan(101, "Ravi", 1000000, "Bengaluru");
        Loan l2 = new PersonalLoan(102, "Neha", 500000, "Education");



        List<Loan> loans = new ArrayList<>();
        loans.add(l1);
        loans.add(l2);

        LoanProvide service = new LoanProvide();

        for (Loan loan : loans) {
            service.printDetails(loan);
        }

        System.out.println("Output");
        System.out.println(loans.get(0));
        System.out.println(loans.get(1).toString());

    }

}