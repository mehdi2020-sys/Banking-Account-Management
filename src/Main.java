// ============================
// :) Mohammad Mehdi Hemati - 4012103056 (:
// Main.java
// Entry point for the Secure Banking System
// ============================

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private static Map<String, BankAccount> accounts = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

//        public static void printSkullSplash() {
            System.out.println("   .-.");
            System.out.println("  (o o)   ");
            System.out.println("   |=|    ");
            System.out.println("  __|__   ");
            System.out.println(" /  |  \\  ");
            System.out.println("|   |   | ");
            System.out.println("|  / \\  | ");
            System.out.println("'--' '--' ");
//        }

        System.out.println("🔒 Welcome to Secure Bank System 🔒");

        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    createAccount();
                    break;
                case "2":
                    deposit();
                    break;
                case "3":
                    withdraw();
                    break;
                case "4":
                    checkBalance();
                    break;
                case "5":
                    running = false;
                    System.out.println("👋 Exiting system. Goodbye!");
                    break;
                default:
                    System.out.println("❌ Invalid choice. Try again!");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n======= 🏦 MENU =======");
        System.out.println("1️⃣ Create Account");
        System.out.println("2️⃣ Deposit Money");
        System.out.println("3️⃣ Withdraw Money");
        System.out.println("4️⃣ Check Balance");
        System.out.println("5️⃣ Exit");
        System.out.print("➡️ Choose an option: ");
    }

    private static void createAccount() {
        System.out.print("Enter account number: ");
        String number = scanner.nextLine();

        if (accounts.containsKey(number)) {
            System.out.println("⚠️ Account already exists!");
            return;
        }

        System.out.print("Enter holder name: ");
        String name = scanner.nextLine();

        System.out.print("Enter initial balance: ");
        double balance = Double.parseDouble(scanner.nextLine());

        BankAccount account = new BankAccount(number, name, balance);
        accounts.put(number, account);

        TransactionLogger.logTransaction(number, "AccountCreated", balance, "New account created");
        System.out.println("✅ Account created successfully!");
    }

    private static void deposit() {
        System.out.print("Enter account number: ");
        String number = scanner.nextLine();

        BankAccount account = accounts.get(number);
        if (account == null) {
            System.out.println("❌ Account not found!");
            return;
        }

        System.out.print("Enter amount to deposit: ");
        double amount = Double.parseDouble(scanner.nextLine());

        account.deposit(amount);
        TransactionLogger.logTransaction(number, "Deposit", amount, "Deposit successful");
    }

    private static void withdraw() {
        System.out.print("Enter account number: ");
        String number = scanner.nextLine();

        BankAccount account = accounts.get(number);
        if (account == null) {
            System.out.println("❌ Account not found!");
            return;
        }

        System.out.print("Enter amount to withdraw: ");
        double amount = Double.parseDouble(scanner.nextLine());

        boolean success = account.withdraw(amount);
        if (success) {
            TransactionLogger.logTransaction(number, "Withdraw", amount, "Withdrawal successful");
        } else {
            TransactionLogger.logTransaction(number, "Withdraw", amount, "Insufficient funds");
        }
    }

    private static void checkBalance() {
        System.out.print("Enter account number: ");
        String number = scanner.nextLine();

        BankAccount account = accounts.get(number);
        if (account == null) {
            System.out.println("❌ Account not found!");
            return;
        }

        System.out.println("💰 Current Balance: $" + account.getBalance());
        TransactionLogger.logTransaction(number, "CheckBalance", 0, "Balance checked");
    }
}
