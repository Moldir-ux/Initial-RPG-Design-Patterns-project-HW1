import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import java.util.Base64;
import java.util.Scanner;

public class crypt {

    public static SecretKey generateKey(String keyText) throws Exception {
        byte[] keyBytes = keyText.getBytes("UTF-8");

        // DES requires exactly 8 bytes
        byte[] key = new byte[8];
        for (int i = 0; i < 8; i++) {
            if (i < keyBytes.length) {
                key[i] = keyBytes[i];
            } else {
                key[i] = 0;
            }
        }

        DESKeySpec desKeySpec = new DESKeySpec(key);
        SecretKeyFactory keyFactory = SecretKeyFactory.getInstance("DES");
        return keyFactory.generateSecret(desKeySpec);
    }

    public static void main(String[] args) {
        try {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Enter plaintext or ciphertext: ");
            String inputText = scanner.nextLine();

            System.out.print("Enter secret key (max 8 characters): ");
            String keyText = scanner.nextLine();

            System.out.print("Choose mode (encrypt/decrypt): ");
            String mode = scanner.nextLine();

            SecretKey secretKey = generateKey(keyText);
            Cipher cipher = Cipher.getInstance("DES/ECB/PKCS5Padding");

            if (mode.equalsIgnoreCase("encrypt")) {

                cipher.init(Cipher.ENCRYPT_MODE, secretKey);
                byte[] encryptedBytes = cipher.doFinal(inputText.getBytes("UTF-8"));

                String encryptedText = Base64.getEncoder().encodeToString(encryptedBytes);
                System.out.println("Encrypted text: " + encryptedText);

            } else if (mode.equalsIgnoreCase("decrypt")) {

                cipher.init(Cipher.DECRYPT_MODE, secretKey);
                byte[] decodedBytes = Base64.getDecoder().decode(inputText);
                byte[] decryptedBytes = cipher.doFinal(decodedBytes);

                System.out.println("Decrypted text: " + new String(decryptedBytes, "UTF-8"));

            } else {
                System.out.println("Invalid mode selected.");
            }

            scanner.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
