// ============================
// Account.java
// Parent class for all account types
// ============================

import java.text.DecimalFormat;

public class Account {
    // Unique account number
    protected String accountNumber;
    // Account balance
    protected double balance;
    // Customer's full name
    protected String customerName;

    // For formatting balance output
    private static final DecimalFormat df = new DecimalFormat("0.00");

    // Constructor
    public Account(String accountNumber, String customerName, double initialBalance) {
        this.accountNumber = accountNumber;
        this.customerName = customerName;
        this.balance = initialBalance;
    }

    // Deposit money into the account
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("[INFO] Deposit successful. New balance: $" + df.format(balance));
        } else {
            System.out.println("[ERROR] Deposit amount must be positive.");
        }
    }

    // Withdraw money (can be overridden in child classes)
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("[ERROR] Withdrawal amount must be positive.");
            return false;
        }
        if (amount > balance) {
            System.out.println("[ERROR] Insufficient balance.");
            return false;
        }
        balance -= amount;
        System.out.println("[INFO] Withdrawal successful. Remaining balance: $" + df.format(balance));
        return true;
    }

    // Get current balance
    public double getBalance() {
        return balance;
    }

    // Display account information
    public void displayInfo() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Balance: $" + df.format(balance));
    }

    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getCustomerName() {
        return customerName;
    }
}
