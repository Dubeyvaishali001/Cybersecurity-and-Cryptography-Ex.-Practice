import java.util.Scanner;

public class ChineseRemainderTheorem {
    //no of eq
    //mod 1
    //rem1
    //same for 3 eq

    
    public static int modInverse(int a, int m) {
        a = a % m;
        for (int x = 1; x < m; x++) {
            if ((a * x) % m == 1) {
                return x;
            }
        }
        return -1; 
    }

    
    public static int chineseRemainder(int[] nums, int[] rem) {
        int prod = 1;
        for (int num : nums) {
            prod *= num;
        }

        int result = 0;
        for (int i = 0; i < nums.length; i++) {
            int ni = nums[i];
            int ri = rem[i];
            int pi = prod / ni;
            result += ri * modInverse(pi, ni) * pi;
        }
        return result % prod;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        System.out.print("Enter the number of equations: ");
        int n = scanner.nextInt();

        int[] nums = new int[n];
        int[] rem = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter modulus " + (i + 1) + ": ");
            nums[i] = scanner.nextInt();
            System.out.print("Enter remainder " + (i + 1) + ": ");
            rem[i] = scanner.nextInt();
        }

        
        int result = chineseRemainder(nums, rem);
        System.out.println("The solution is: " + result);
        
        scanner.close();
    }
}
