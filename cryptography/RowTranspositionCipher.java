import java.util.Arrays;
import java.util.Scanner;
//message 
//key to encrypt

public class RowTranspositionCipher {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Choose an option:");
        System.out.println("1. Encrypt a message");
        System.out.println("2. Decrypt a message");
        int choice = scanner.nextInt();
        scanner.nextLine();

        if (choice == 1) {
            System.out.print("Enter the message to encrypt: ");
            String message = scanner.nextLine().replaceAll(" ", "").toUpperCase();

            System.out.print("Enter the key (numbers separated by spaces): ");
            String[] keyStrings = scanner.nextLine().split(" ");
            int[] key = Arrays.stream(keyStrings).mapToInt(Integer::parseInt).toArray();

            String encryptedMessage = encrypt(message, key);
            System.out.println("Encrypted Message: " + encryptedMessage);
        } else if (choice == 2) {
            System.out.print("Enter the message to decrypt: ");
            String encryptedMessage = scanner.nextLine().replaceAll(" ", "").toUpperCase();

            System.out.print("Enter the key (numbers separated by spaces): ");
            String[] keyStrings = scanner.nextLine().split(" ");
            int[] key = Arrays.stream(keyStrings).mapToInt(Integer::parseInt).toArray();

            String decryptedMessage = decrypt(encryptedMessage, key);
            System.out.println("Decrypted Message: " + decryptedMessage);
        } else {
            System.out.println("Invalid option. Please choose 1 or 2.");
        }

        scanner.close();
    }

    public static String encrypt(String message, int[] key) {
        int numRows = (int) Math.ceil((double) message.length() / key.length);
        char[][] grid = new char[numRows][key.length];

        int index = 0;
        for (int i = 0; i < numRows; i++) {
            for (int j = 0; j < key.length; j++) {
                if (index < message.length()) {
                    grid[i][j] = message.charAt(index++);
                } else {
                    grid[i][j] = 'X';
                }
            }
        }

        StringBuilder encrypted = new StringBuilder();
        for (int k : key) {
            for (int i = 0; i < numRows; i++) {
                if (k - 1 < key.length) {
                    char ch = grid[i][k - 1];
                    encrypted.append(ch);
                }
            }
        }

        return encrypted.toString();
    }

    public static String decrypt(String encrypted, int[] key) {
        int numRows = (int) Math.ceil((double) encrypted.length() / key.length);
        char[][] grid = new char[numRows][key.length];

        int[] keyOrder = new int[key.length];
        for (int i = 0; i < key.length; i++) {
            keyOrder[key[i] - 1] = i;
        }

        int index = 0;
        for (int col = 0; col < key.length; col++) {
            int columnPosition = keyOrder[col];
            for (int row = 0; row < numRows; row++) {
                if (index < encrypted.length()) {
                    grid[row][columnPosition] = encrypted.charAt(index++);
                }
            }
        }

        StringBuilder decrypted = new StringBuilder();
        for (int i = 0; i < numRows; i++) {
            for (int j = 0; j < key.length; j++) {
                decrypted.append(grid[i][j]);
            }
        }

        return decrypted.toString().replace("X", "");
    }
}
