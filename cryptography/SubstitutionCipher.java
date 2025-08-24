import java.util.Scanner;

public class SubstitutionCipher {

    public static final String ALPHABET = "abcdefghijklmnopqrstuvwxyz";
    public static final char[] SUBSTITUTION = {
            'Q', 'W', 'E', 'R', 'T', 'Y', 'U', 'I', 'O', 'P',
            'A', 'S', 'D', 'F', 'G', 'H', 'J', 'K', 'L', 'Z',
            'X', 'C', 'V', 'B', 'N', 'M'
    };

    public static String encrypt(String text) {
        text = text.toLowerCase();
        StringBuilder encryptedText = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            int index = ALPHABET.indexOf(ch);

            if (index != -1) {
                encryptedText.append(SUBSTITUTION[index]);
            } else {
                encryptedText.append(ch);
            }
        }

        return encryptedText.toString();
    }

    public static String decrypt(String text) {
        StringBuilder decryptedText = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            int index = -1;

            for (int j = 0; j < SUBSTITUTION.length; j++) {
                if (SUBSTITUTION[j] == ch) {
                    index = j;
                    break;
                }
            }

            if (index != -1) {
                decryptedText.append(ALPHABET.charAt(index));
            } else {
                decryptedText.append(ch);
            }
        }

        return decryptedText.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Select an option: ");
        System.out.println("1. Encryption");
        System.out.println("2. Decryption");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter a string: ");
        String text = sc.nextLine();

        if (choice == 1) {

            String encryptedText = encrypt(text);
            System.out.println("Encrypted Text: " + encryptedText);
        } else if (choice == 2) {

            String decryptedText = decrypt(text);
            System.out.println("Decrypted Text: " + decryptedText);
        } else {
            System.out.println("Invalid option selected.");
        }

        sc.close();
    }
}
