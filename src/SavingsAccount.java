// ============================
// SavingsAccount.java
// Child class - represents a savings account
// Inherits from Account
// ============================

public class SavingsAccount extends Account {
    // Additional attribute: interest rate (e.g., 0.03 for 3%)
    private double interestRate;

    // Constructor
    public SavingsAccount(String accountNumber, String customerName, double initialBalance, double interestRate) {
        super(accountNumber, customerName, initialBalance);
        this.interestRate = interestRate;
    }

    // Override deposit method to add interest after each deposit
    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            // Apply interest after deposit
            double interest = balance * interestRate;
            balance += interest;
            System.out.println("[INFO] Deposit successful with interest. New balance: $" + String.format("%.2f", balance));
        } else {
            System.out.println("[ERROR] Deposit amount must be positive.");
        }
    }

    // Override withdraw method (no special limit, but must have enough balance)
    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("[ERROR] Withdrawal amount must be positive.");
            return false;
        }
        if (amount > balance) {
            System.out.println("[ERROR] Insufficient balance for withdrawal.");
            return false;
        }
        balance -= amount;
        System.out.println("[INFO] Withdrawal successful. Remaining balance: $" + String.format("%.2f", balance));
        return true;
    }

    // Display account information (override to show interest rate)
    @Override
    public void displayInfo() {
        System.out.println("=== Savings Account Information ===");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Balance: $" + String.format("%.2f", balance));
        System.out.println("Interest Rate: " + (interestRate * 100) + "%");
    }

    // Getter for interest rate
    public double getInterestRate() {
        return interestRate;
    }
}
