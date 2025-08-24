import java.util.Scanner;

public class ModularArithmetic {

    
    public static int modularExponentiation(int base, int exponent, int modulus) {
        int result = 1;
        base = base % modulus; 

        while (exponent > 0) {
           
            if ((exponent & 1) == 1) {
                result = (result * base) % modulus;
            }
            
            exponent = exponent >> 1;
            base = (base * base) % modulus;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.println("Enter the base: ");
        int base = sc.nextInt();

        System.out.println("Enter the exponent: ");
        int exponent = sc.nextInt();

        System.out.println("Enter the modulus: ");
        int modulus = sc.nextInt();

        int result = modularExponentiation(base, exponent, modulus);

        System.out.println("Result of (" + base + "^" + exponent + ") % " + modulus + " is: " + result);

        sc.close();
    }
}