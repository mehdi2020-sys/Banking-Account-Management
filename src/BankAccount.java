// ============================
// BankAccount.java
// Represents a single bank account with basic operations
// ============================

import java.text.DecimalFormat;

public class BankAccount {
    private String accountNumber;
    private String holderName;
    private double balance;

    // For formatting money values
    private static final DecimalFormat df = new DecimalFormat("#,###.00");

    // Constructor
    public BankAccount(String accountNumber, String holderName, double initialBalance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = initialBalance;
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("❌ Invalid deposit amount.");
            return;
        }
        balance += amount;
        System.out.println("✅ Successfully deposited $" + df.format(amount));
    }

    // Withdraw method
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("❌ Invalid withdrawal amount.");
            return false;
        }
        if (amount > balance) {
            System.out.println("⚠️ Insufficient funds! Available: $" + df.format(balance));
            return false;
        }
        balance -= amount;
        System.out.println("💸 Successfully withdrew $" + df.format(amount));
        return true;
    }

    // Getter for balance
    public double getBalance() {
        return balance;
    }

    // Getter for account number
    public String getAccountNumber() {
        return accountNumber;
    }

    // Getter for holder name
    public String getHolderName() {
        return holderName;
    }

    // Display account info
    public void showInfo() {
        System.out.println("🏦 Account: " + accountNumber +
                " | Holder: " + holderName +
                " | Balance: $" + df.format(balance));
    }
}
