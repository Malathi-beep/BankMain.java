
package com.bank.finance;

// Interface
interface InterestRate {
    double calculateInterest(double amount);
}

// Savings Account
class SavingsAccount implements InterestRate {
    public double calculateInterest(double amount) {
        return amount * 0.04;   // 4%
    }
}

// Current Account
class CurrentAccount implements InterestRate {
    public double calculateInterest(double amount) {
        return amount * 0.02;   // 2%
    }
}

// Loan Account
class LoanAccount implements InterestRate {
    public double calculateInterest(double amount) {
        return amount * 0.06;   // 6%
    }
}

// Main Class
public class BankMain {
    public static void main(String[] args) {

        SavingsAccount sa = new SavingsAccount();
        CurrentAccount ca = new CurrentAccount();
        LoanAccount la = new LoanAccount();

        System.out.println("Savings Interest: " + sa.calculateInterest(10000));
        System.out.println("Current Interest: " + ca.calculateInterest(10000));
        System.out.println("Loan Interest: " + la.calculateInterest(10000));
    }
}
