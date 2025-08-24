import java.util.Scanner;

public class Caesar {
    public static final String ALPHABET = "abcdefghijklmnopqrstuvwxyz";

    public static String encryptData(String inputStr, int shiftKey) {
        inputStr = inputStr.toLowerCase();
        String encryptStr = "";
        for (int i = 0; i < inputStr.length(); i++) {
            int pos = ALPHABET.indexOf(inputStr.charAt(i));
            if (pos == -1) {
                encryptStr += inputStr.charAt(i);
            } else {
                int encryptPos = (shiftKey + pos) % 26;
                char encryptChar = ALPHABET.charAt(encryptPos);
                encryptStr += encryptChar;
            }
        } 
        return encryptStr;
    }

    public static String decryptData(String inputStr, int shiftKey) {
        inputStr = inputStr.toLowerCase();
        String decryptStr = "";
        for (int i = 0; i < inputStr.length(); i++) {
            int pos = ALPHABET.indexOf(inputStr.charAt(i));
            if (pos == -1) {
                decryptStr += inputStr.charAt(i);
            } else {
                int decryptPos = (pos - shiftKey) % 26;
                if (decryptPos < 0) {
                    decryptPos += 26;
                }
                char decryptChar = ALPHABET.charAt(decryptPos);
                decryptStr += decryptChar;
            }
        }
        return decryptStr;
    }

    public static void bruteForceAttack(String encryptedText) {
        for (int i = 1; i < 26; i++) {
            String decryptedText = decryptData(encryptedText, i);
            System.out.println("Shift " + i + ": " + decryptedText);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string for encryption using Caesar Cipher: ");
        String inputStr = sc.nextLine();

        System.out.println("Enter the value by which each character in the plaintext message gets shifted: ");
        int shiftKey = Integer.parseInt(sc.nextLine());

        String encryptedData = encryptData(inputStr, shiftKey);
        System.out.println("Encrypted Data ===> " + encryptedData);

        System.out.println("\nBrute-force Decryptions:");
        bruteForceAttack(encryptedData);

        sc.close();
    }
}
