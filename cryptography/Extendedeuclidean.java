import java.util.Scanner;

public class Extendedeuclidean {
    //gcd 
    //2694
    //2649
    //verificartion
    
    static class Result {
        int gcd;
        int x;
        int y;

        public Result(int gcd, int x, int y) {
            this.gcd = gcd;
            this.x = x;
            this.y = y;
        }
    }

    
    public static Result extendedEuclidean(int a, int b) {
        
        if (b == 0) {
            return new Result(a, 1, 0);
        }

        
        Result nextResult = extendedEuclidean(b, a % b);
        int gcd = nextResult.gcd;
        int x = nextResult.y;
        int y = nextResult.x - (a / b) * nextResult.y;

        return new Result(gcd, x, y);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        System.out.print("Enter the first number (a): ");
        int a = scanner.nextInt();

        System.out.print("Enter the second number (b): ");
        int b = scanner.nextInt();

        
        Result result = extendedEuclidean(a, b);

        
        System.out.println("GCD of " + a + " and " + b + " is: " + result.gcd);
        System.out.println("Coefficients x and y are: x = " + result.x + ", y = " + result.y);
        System.out.println("Verification: " + a + " * " + result.x + " + " + b + " * " + result.y + " = " + result.gcd);

        
        scanner.close();
    }
}
