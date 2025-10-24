// ============================
// AESEncryption.java
// Provides AES encryption and decryption utilities
// ============================

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

public class AESEncryption {

    // AES requires a key of 16, 24, or 32 bytes (128, 192, or 256 bits)
    private static final String ALGORITHM = "AES";

    /**
     * Encrypts plain text using AES algorithm.
     * @param plainText the input text to encrypt
     * @param secretKey the secret key (must be 16 chars for 128-bit AES)
     * @return the encrypted (Base64 encoded) string
     */
    public static String encrypt(String plainText, String secretKey) {
        try {
            // Prepare AES key
            SecretKeySpec keySpec = new SecretKeySpec(secretKey.getBytes(), ALGORITHM);

            // Initialize cipher for encryption
            Cipher cipher = Cipher.getInstance(ALGORITHM);
            cipher.init(Cipher.ENCRYPT_MODE, keySpec);

            // Perform encryption
            byte[] encryptedBytes = cipher.doFinal(plainText.getBytes());

            // Encode to Base64 for safe storage in file
            return Base64.getEncoder().encodeToString(encryptedBytes);
        } catch (Exception e) {
            System.out.println("[ERROR] AES Encryption failed: " + e.getMessage());
            return null;
        }
    }

    /**
     * Decrypts a Base64 encoded AES-encrypted string.
     * @param cipherText the encrypted Base64 string
     * @param secretKey the same secret key used for encryption
     * @return the decrypted plain text
     */
    public static String decrypt(String cipherText, String secretKey) {
        try {
            // Prepare AES key
            SecretKeySpec keySpec = new SecretKeySpec(secretKey.getBytes(), ALGORITHM);

            // Initialize cipher for decryption
            Cipher cipher = Cipher.getInstance(ALGORITHM);
            cipher.init(Cipher.DECRYPT_MODE, keySpec);

            // Decode from Base64 and decrypt
            byte[] decodedBytes = Base64.getDecoder().decode(cipherText);
            byte[] decryptedBytes = cipher.doFinal(decodedBytes);

            return new String(decryptedBytes);
        } catch (Exception e) {
            System.out.println("[ERROR] AES Decryption failed: " + e.getMessage());
            return null;
        }
    }
}
