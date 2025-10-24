// Customer.java
// نگهداری اطلاعات مشتری و حساب‌ها. رمز عبور به صورت هش SHA-256 ذخیره می‌شود.
import java.util.ArrayList;
import java.security.MessageDigest;

public class Customer {
    private String name;
    private String passwordHash; // هش SHA-256 رمز عبور (رمز خام ذخیره نمی‌شود)
    private ArrayList<Account> accounts;

    public Customer(String name, String password) {
        this.name = name;
        this.passwordHash = hashPassword(password);
        this.accounts = new ArrayList<>();
    }

    // هش کردن رمز با SHA-256 (برای تمرین — در عمل از salt+bcrypt/argon2 استفاده کنید)
    private String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = md.digest(password.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder();
            for (byte b : hashBytes) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (Exception e) {
            throw new RuntimeException("خطا در رمزگذاری رمز عبور!");
        }
    }

    // بررسی اعتبارسنجی با پسورد ورودی (پسفریز خام را گرفته، هش می‌کند و مقایسه می‌کند)
    public boolean authenticate(String password) {
        return this.passwordHash.equals(hashPassword(password));
    }

    // افزودن حساب به مشتری
    public void addAccount(Account account) {
        accounts.add(account);
    }

    // نمایش همه حساب‌ها (استفاده از حلقه for-each)
    public void listAccounts() {
        System.out.println("💳 حساب‌های " + name + ":");
        for (Account acc : accounts) {
            acc.displayInfo();
        }
    }

    // پیدا کردن حساب بر اساس شماره حساب
    public Account findAccount(String accountNumber) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber().equals(accountNumber)) return acc;
        }
        return null;
    }

    public String getName() {
        return name;
    }
}
