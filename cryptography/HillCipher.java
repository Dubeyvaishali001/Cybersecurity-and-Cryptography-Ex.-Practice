import java.util.Scanner;

//matrix
//and ext to encrypt

public class HillCipher {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HillCipher cipher = new HillCipher();

        System.out.println("1. Encrypt text");
        System.out.println("2. Decrypt text");
        System.out.print("Select your choice: ");
        int choice = scanner.nextInt();

        System.out.print("Enter 2x2 key matrix:\n");
        int[][] keyMatrix = new int[2][2];
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                keyMatrix[i][j] = scanner.nextInt();
            }
        }

        scanner.nextLine();
        if (choice == 1) {
            System.out.print("Enter text to encrypt: ");
            String plainText = scanner.nextLine();
            String encryptedText = cipher.encrypt(plainText, keyMatrix);
            System.out.println("Encrypted text: " + encryptedText);
        } else if (choice == 2) {
            System.out.print("Enter text to decrypt: ");
            String cipherText = scanner.nextLine();
            try {
                String decryptedText = cipher.decrypt(cipherText, keyMatrix);
                System.out.println("Decrypted text: " + decryptedText);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        } else {
            System.out.println("Invalid choice");
        }

        scanner.close();
    }

    public String encrypt(String plainText, int[][] keyMatrix) {
        plainText = plainText.toUpperCase().replaceAll("[^A-Z]", "");
        int[] plainTextVector = new int[plainText.length()];
        for (int i = 0; i < plainText.length(); i++) {
            plainTextVector[i] = plainText.charAt(i) - 'A';
        }

        StringBuilder cipherText = new StringBuilder();
        for (int i = 0; i < plainTextVector.length; i += 2) {
            int[] vector = new int[2];
            vector[0] = plainTextVector[i];
            vector[1] = (i + 1 < plainTextVector.length) ? plainTextVector[i + 1] : 'X' - 'A';

            int[] result = new int[2];
            result[0] = (keyMatrix[0][0] * vector[0] + keyMatrix[0][1] * vector[1]) % 26;
            result[1] = (keyMatrix[1][0] * vector[0] + keyMatrix[1][1] * vector[1]) % 26;

            cipherText.append((char) (result[0] + 'A'));
            cipherText.append((char) (result[1] + 'A'));
        }

        return cipherText.toString();
    }

    public String decrypt(String cipherText, int[][] keyMatrix) throws Exception {
        int[][] inverseMatrix = findInverseMatrix(keyMatrix);
        cipherText = cipherText.toUpperCase().replaceAll("[^A-Z]", "");
        int[] cipherTextVector = new int[cipherText.length()];
        for (int i = 0; i < cipherText.length(); i++) {
            cipherTextVector[i] = cipherText.charAt(i) - 'A';
        }

        StringBuilder plainText = new StringBuilder();
        for (int i = 0; i < cipherTextVector.length; i += 2) {
            int[] vector = new int[2];
            vector[0] = cipherTextVector[i];
            vector[1] = (i + 1 < cipherTextVector.length) ? cipherTextVector[i + 1] : 'X' - 'A';

            int[] result = new int[2];
            result[0] = (inverseMatrix[0][0] * vector[0] + inverseMatrix[0][1] * vector[1]) % 26;
            result[1] = (inverseMatrix[1][0] * vector[0] + inverseMatrix[1][1] * vector[1]) % 26;

            if (result[0] < 0)
                result[0] += 26;
            if (result[1] < 0)
                result[1] += 26;

            plainText.append((char) (result[0] + 'A'));
            plainText.append((char) (result[1] + 'A'));
        }

        return plainText.toString();
    }

    private int[][] findInverseMatrix(int[][] keyMatrix) throws Exception {
        int determinant = (keyMatrix[0][0] * keyMatrix[1][1] - keyMatrix[0][1] * keyMatrix[1][0]) % 26;
        if (determinant < 0)
            determinant += 26;
        int inverseDeterminant = modInverse(determinant, 26);

        if (inverseDeterminant == -1) {
            throw new ArithmeticException("The key matrix is not invertible.");
        }

        int[][] inverseMatrix = new int[2][2];
        inverseMatrix[0][0] = (keyMatrix[1][1] * inverseDeterminant) % 26;
        inverseMatrix[0][1] = (-keyMatrix[0][1] * inverseDeterminant) % 26;
        inverseMatrix[1][0] = (-keyMatrix[1][0] * inverseDeterminant) % 26;
        inverseMatrix[1][1] = (keyMatrix[0][0] * inverseDeterminant) % 26;

        if (inverseMatrix[0][0] < 0)
            inverseMatrix[0][0] += 26;
        if (inverseMatrix[0][1] < 0)
            inverseMatrix[0][1] += 26;
        if (inverseMatrix[1][0] < 0)
            inverseMatrix[1][0] += 26;
        if (inverseMatrix[1][1] < 0)
            inverseMatrix[1][1] += 26;

        return inverseMatrix;
    }

    private int modInverse(int a, int m) {
        a = a % m;
        for (int x = 1; x < m; x++) {
            if ((a * x) % m == 1) {
                return x;
            }
        }
        return -1;
    }
}
