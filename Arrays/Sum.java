import java.util.Scanner;

public class Sum {
    public static void main(String[] args) {
        // Find the sum of elements of array
        // int arr[] = {1,3,5,6,5};
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter the elements of array:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }
        System.out.println("Sum is: " + sum);
        int sum_of_digits = 0;
        while (sum > 0) {
            int rem = sum % 10;
            sum_of_digits += rem;
            sum /= 10;
        }
        System.out.println("Sum of digits: " + sum_of_digits);
    }
}
