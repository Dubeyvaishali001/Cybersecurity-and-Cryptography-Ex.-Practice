import java.util.Scanner;

//take keyword ex hello
//plaintext  enter  world
//o/p ciphertext


class Playfair {

    private char[][] keyMatrix = new char[5][5];

    public Playfair(String key) {
        generateKeyMatrix(key);
    }

    private void generateKeyMatrix(String key) {
        boolean[] alphabetFlag = new boolean[26];
        key = key.toUpperCase().replaceAll("[^A-Z]", "").replace("J", "I");

        int x = 0, y = 0;

        
        for (char ch : key.toCharArray()) {
            if (!alphabetFlag[ch - 'A']) {
                keyMatrix[x][y++] = ch;
                alphabetFlag[ch - 'A'] = true;
                if (y == 5) {
                    y = 0;
                    x++;
                }
            }
        }

        
        for (char ch = 'A'; ch <= 'Z'; ch++) {
            if (ch != 'J' && !alphabetFlag[ch - 'A']) {
                keyMatrix[x][y++] = ch;
                alphabetFlag[ch - 'A'] = true;
                if (y == 5) {
                    y = 0;
                    x++;
                }
            }
        }
    }

    public String encrypt(String plaintext) {
        plaintext = prepareText(plaintext.toUpperCase());
        StringBuilder ciphertext = new StringBuilder();

        for (int i = 0; i < plaintext.length(); i += 2) {
            char a = plaintext.charAt(i);
            char b = plaintext.charAt(i + 1);

            int[] posA = findPosition(a);
            int[] posB = findPosition(b);

            if (posA[0] == posB[0]) { 
                ciphertext.append(keyMatrix[posA[0]][(posA[1] + 1) % 5]);
                ciphertext.append(keyMatrix[posB[0]][(posB[1] + 1) % 5]);
            } else if (posA[1] == posB[1]) { 
                ciphertext.append(keyMatrix[(posA[0] + 1) % 5][posA[1]]);
                ciphertext.append(keyMatrix[(posB[0] + 1) % 5][posB[1]]);
            } else { 
                ciphertext.append(keyMatrix[posA[0]][posB[1]]);
                ciphertext.append(keyMatrix[posB[0]][posA[1]]);
            }
        }

        return ciphertext.toString();
    }

    public String decrypt(String ciphertext) {
        StringBuilder plaintext = new StringBuilder();

        for (int i = 0; i < ciphertext.length(); i += 2) {
            char a = ciphertext.charAt(i);
            char b = ciphertext.charAt(i + 1);

            int[] posA = findPosition(a);
            int[] posB = findPosition(b);

            if (posA[0] == posB[0]) { 
                plaintext.append(keyMatrix[posA[0]][(posA[1] + 4) % 5]);
                plaintext.append(keyMatrix[posB[0]][(posB[1] + 4) % 5]);
            } else if (posA[1] == posB[1]) {
                plaintext.append(keyMatrix[(posA[0] + 4) % 5][posA[1]]);
                plaintext.append(keyMatrix[(posB[0] + 4) % 5][posB[1]]);
            } else { 
                plaintext.append(keyMatrix[posA[0]][posB[1]]);
                plaintext.append(keyMatrix[posB[0]][posA[1]]);
            }
        }

        return plaintext.toString();
    }

    private String prepareText(String text) {
        StringBuilder sb = new StringBuilder(text.replaceAll("[^A-Z]", "").replace("J", "I"));

        for (int i = 0; i < sb.length() - 1; i += 2) {
            if (sb.charAt(i) == sb.charAt(i + 1)) {
                sb.insert(i + 1, 'X');
            }
        }

        if (sb.length() % 2 != 0) {
            sb.append('X');
        }

        return sb.toString();
    }

    private int[] findPosition(char ch) {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (keyMatrix[i][j] == ch) {
                    return new int[]{i, j};
                }
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter the keyword for Playfair Cipher:");
        String key = scanner.nextLine();
        
        Playfair cipher = new Playfair(key);
        
        System.out.println("Enter the plaintext to be encrypted:");
        String plaintext = scanner.nextLine();
        String ciphertext = cipher.encrypt(plaintext);
        System.out.println("Ciphertext: " + ciphertext);
        
        System.out.println("Enter the ciphertext to be decrypted:");
        String encryptedText = scanner.nextLine();
        String decryptedText = cipher.decrypt(encryptedText);
        System.out.println("Decrypted Text: " + decryptedText);
        
        scanner.close();
    }
}
