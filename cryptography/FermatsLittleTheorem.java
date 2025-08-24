import java.util.Scanner;

public class FermatsLittleTheorem {
    //a 5
    //m 7
    //a power m-1 mod p ==1

    public static long modularExponentiation(int base, int exponent, int mod) {
        long result = 1;
        base = base % mod;

        while (exponent > 0) {
            if ((exponent & 1) == 1) {
                result = (result * base) % mod;
            }
            exponent >>= 1;
            base = (base * base) % mod;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a (integer not divisible by p): ");
        int a = scanner.nextInt();
        System.out.print("Enter p (a prime number): ");
        int p = scanner.nextInt();

        if (p < 2 || !isPrime(p)) {
            System.out.println("p must be a prime number.");
            return;
        }

        if (a % p == 0) {
            System.out.println("a must not be divisible by p.");
            return;
        }

        long result = modularExponentiation(a, p - 1, p);
        System.out.println(a + "^(" + (p - 1) + ") mod " + p + " = " + result);

        scanner.close();
    }

    public static boolean isPrime(int num) {
        if (num <= 1)
            return false;
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0)
                return false;
        }
        return true;
    }
}
