
import java.util.Scanner;

public class EulersTheorem {
    
    
    public static int gcd(int a, int b) {
        if (b == 0)
            return a;
        return gcd(b, a % b);
    }

    
    public static int phi(int n) {
        int result = n;
        for (int p = 2; p * p <= n; p++) {
            if (n % p == 0) {
                while (n % p == 0)
                    n /= p;
                result -= result / p;
            }
        }
        if (n > 1)
            result -= result / n;
        return result;
    }

    
    public static int modularExponentiation(int a, int b, int mod) {
        int result = 1;
        a = a % mod;
        while (b > 0) {
            if ((b & 1) == 1)
                result = (result * a) % mod;
            b >>= 1;
            a = (a * a) % mod;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter value of a: ");
        int a = scanner.nextInt();
        System.out.print("Enter value of n: ");
        int n = scanner.nextInt();

        if (gcd(a, n) != 1) {
            System.out.println("a and n are not coprime. Euler's theorem cannot be applied.");
        } else {
            int phiN = phi(n);
            int result = modularExponentiation(a, phiN, n);
            System.out.println("Result of a^phi(n) mod n: " + result);
        }
        
        scanner.close();
    }
}


