import java.util.Arrays;
import java.util.Scanner;

public class Practice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER SIZE OF ARRAY:");
        int n = sc.nextInt();

        int[] array = new int[n];
        System.out.println("Enter array elements:");

        // Corrected array input loop
        for (int i = 0; i < n; i++) {
            array[i] = sc.nextInt();
        }

        // Sorting the array
        Arrays.sort(array);

        // Displaying the sorted array
        System.out.println("Sorted array is:");
        for (int i = 0; i < n; i++) {
            System.out.print(array[i] + " ");
        }
    }
}
