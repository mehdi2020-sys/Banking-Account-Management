// ============================
// TransactionLogger.java
// Handles secure logging of all account transactions
// Uses AES encryption for privacy
// ============================

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TransactionLogger {

    // File name for logs
    private static final String LOG_FILE = "transactions.log";

    // AES secret key (must be 16 chars for 128-bit encryption)
    private static final String SECRET_KEY = "MyBankKey1234567";

    // Date-time formatter for log timestamps
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * Logs a transaction securely using AES encryption.
     * @param accountNumber Account involved in transaction
     * @param type Transaction type (Deposit / Withdraw / Error / Info)
     * @param amount Amount involved
     * @param message Additional message or result
     */
    public static void logTransaction(String accountNumber, String type, double amount, String message) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(LOG_FILE, true))) {

            String timestamp = LocalDateTime.now().format(formatter);
            String plainLog = String.format("[%s] - Account: %s - Type: %s - Amount: $%.2f - Message: %s",
                    timestamp, accountNumber, type, amount, message);

            // Encrypt log before writing
            String encryptedLog = AESEncryption.encrypt(plainLog, SECRET_KEY);

            // Write encrypted line to file
            writer.write(encryptedLog);
            writer.newLine();

        } catch (IOException e) {
            System.out.println("[ERROR] Failed to write transaction log: " + e.getMessage());
        }
    }

    /**
     * Decrypts a single log line (for demonstration or debugging)
     * @param encryptedLog Encrypted log text from file
     * @return Decrypted log message
     */
    public static String decryptLog(String encryptedLog) {
        return AESEncryption.decrypt(encryptedLog, SECRET_KEY);
    }
}
