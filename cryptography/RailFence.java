import java.util.Scanner;

public class RailFence {

    public static String encrypt(String text, int rails) {
        if (rails == 1)
            return text;

        StringBuilder[] railArray = new StringBuilder[rails];
        for (int i = 0; i < rails; i++) {
            railArray[i] = new StringBuilder();
        }

        int currentRail = 0;
        boolean goingDown = true;

        System.out.println("\nZigzag form during encryption:");
        char[][] zigzagPattern = new char[rails][text.length()];
        for (int i = 0; i < text.length(); i++) {
            railArray[currentRail].append(text.charAt(i));
            zigzagPattern[currentRail][i] = text.charAt(i);

            if (currentRail == 0) {
                goingDown = true;
            } else if (currentRail == rails - 1) {
                goingDown = false;
            }

            currentRail += goingDown ? 1 : -1;
        }

        for (int i = 0; i < rails; i++) {
            for (int j = 0; j < text.length(); j++) {
                if (zigzagPattern[i][j] == 0) {
                    System.out.print("  ");
                } else {
                    System.out.print(zigzagPattern[i][j] + " ");
                }
            }
            System.out.println();
        }

        StringBuilder encryptedText = new StringBuilder();
        for (StringBuilder rail : railArray) {
            encryptedText.append(rail);
        }

        return encryptedText.toString();
    }

    public static String decrypt(String cipherText, int rails) {
        if (rails == 1)
            return cipherText;

        char[][] railPattern = new char[rails][cipherText.length()];

        int currentRail = 0;
        boolean goingDown = true;
        for (int i = 0; i < cipherText.length(); i++) {
            railPattern[currentRail][i] = '*';

            if (currentRail == 0) {
                goingDown = true;
            } else if (currentRail == rails - 1) {
                goingDown = false;
            }

            currentRail += goingDown ? 1 : -1;
        }

        int index = 0;
        for (int row = 0; row < rails; row++) {
            for (int col = 0; col < cipherText.length(); col++) {
                if (railPattern[row][col] == '*' && index < cipherText.length()) {
                    railPattern[row][col] = cipherText.charAt(index++);
                }
            }
        }

        StringBuilder decryptedText = new StringBuilder();
        currentRail = 0;
        goingDown = true;
        for (int i = 0; i < cipherText.length(); i++) {
            decryptedText.append(railPattern[currentRail][i]);

            if (currentRail == 0) {
                goingDown = true;
            } else if (currentRail == rails - 1) {
                goingDown = false;
            }

            currentRail += goingDown ? 1 : -1;
        }

        return decryptedText.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Choose an option:");
        System.out.println("1. Encrypt a message");
        System.out.println("2. Decrypt a message");
        int option = scanner.nextInt();
        scanner.nextLine();

        if (option == 1) {
            System.out.println("Enter the text to encrypt:");
            String text = scanner.nextLine();

            System.out.println("Enter the number of rails:");
            int rails = scanner.nextInt();
            scanner.nextLine();

            String encryptedText = encrypt(text, rails);
            System.out.println("\nEncrypted text: " + encryptedText);
        }

        else if (option == 2) {
            System.out.println("Enter the encrypted text:");
            String cipherText = scanner.nextLine();

            System.out.println("Enter the number of rails:");
            int rails = scanner.nextInt();
            scanner.nextLine();

            String decryptedText = decrypt(cipherText, rails);
            System.out.println("\nDecrypted text: " + decryptedText);
        }

        else {
            System.out.println("Invalid option selected!");
        }

        scanner.close();
    }
}
