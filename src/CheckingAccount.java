// ============================
// CheckingAccount.java
// Child class - represents a checking account
// Inherits from Account
// ============================

public class CheckingAccount extends Account {
    // Additional attribute: withdrawal limit
    private double withdrawLimit;

    // Constructor
    public CheckingAccount(String accountNumber, String customerName, double initialBalance, double withdrawLimit) {
        super(accountNumber, customerName, initialBalance);
        this.withdrawLimit = withdrawLimit;
    }

    // Override withdraw method to apply withdrawal limit
    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("[ERROR] Withdrawal amount must be positive.");
            return false;
        }
        if (amount > withdrawLimit) {
            System.out.println("[ERROR] Withdrawal amount exceeds the allowed limit ($" + withdrawLimit + ").");
            return false;
        }
        if (amount > balance) {
            System.out.println("[ERROR] Insufficient balance.");
            return false;
        }
        balance -= amount;
        System.out.println("[INFO] Withdrawal successful. Remaining balance: $" + String.format("%.2f", balance));
        return true;
    }

    // Display account information (override)
    @Override
    public void displayInfo() {
        System.out.println("=== Checking Account Information ===");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Balance: $" + String.format("%.2f", balance));
        System.out.println("Withdrawal Limit: $" + withdrawLimit);
    }

    // Getter for withdraw limit
    public double getWithdrawLimit() {
        return withdrawLimit;
    }
}
