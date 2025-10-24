// Transaction.java
// شیئی ساده برای نگهداری اطلاعات هر تراکنش برای لاگ کردن
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    public enum Type { DEPOSIT, WITHDRAW }
    private Type type;
    private String accountNumber;
    private double amount;
    private String performedBy; // نام مشتری یا آی‌دی
    private String timestamp;

    public Transaction(Type type, String accountNumber, double amount, String performedBy) {
        this.type = type;
        this.accountNumber = accountNumber;
        this.amount = amount;
        this.performedBy = performedBy;
        // ذخیره زمان تراکنش به صورت رشته قابل خواندن
        this.timestamp = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
    }

    // تبدیل تراکنش به یک رشته JSON-like برای لاگ کردن (می‌توان به فرمت واقعی JSON هم تبدیل کرد)
    public String serialize() {
        return String.format(
                "{\"timestamp\":\"%s\",\"performedBy\":\"%s\",\"account\":\"%s\",\"type\":\"%s\",\"amount\":%.2f}",
                timestamp, performedBy, accountNumber, type.name(), amount
        );
    }

    @Override
    public String toString() {
        return serialize();
    }
}
