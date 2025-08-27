package lib.oop;

import java.util.Scanner;

public class BankAccount {
    Scanner sc = new Scanner(System.in);
    private String AccountholderName;
    private int accountNumber;
    private double balance;

    public void set(String AccName, int acnum, double bal) {
        this.AccountholderName = AccName;
        this.accountNumber = acnum;
        this.balance = bal;
    }

    public void depositMoney(double amount) {
        balance = balance + amount;
        System.out.println("Deposit amount  " + amount);
        System.out.println("Total Account Balance" + balance);
    }

    public void withdrawMonery(double amount) {
        if (amount > 0 && amount < balance) {
            balance = balance - amount;
            System.out.println("Withdraw amount  " + amount);
        } else {
            System.out.println("Insufficient balance");
        }
        System.out.println("After withdraw total balance is " + balance);
    }

    public void displayAccountdetails() {
        System.out.println("Account Holder name   " + AccountholderName);
        System.out.println("Account  Number    " + accountNumber);
        System.out.println("Inital Account Balance   " + balance);
    }
}
