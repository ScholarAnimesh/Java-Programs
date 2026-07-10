import java.util.Scanner;

public class prefixSum {

    static void printArray(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i] + " ");
        }
        System.out.println();
    }

    static int[] makeprefixSum(int arr[]) {
        int n = arr.length;

        for (int i = 1; i < n; i++) {
            arr[i] = arr[i - 1] + arr[i];
        }
        return arr;

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of array: ");
        int k = sc.nextInt();
        int arr[] = new int[k];
        System.out.println("Enter Elements: ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Original array:");
        printArray(arr);
        int pref[] = makeprefixSum(arr);

        System.out.println("Enter number of queries: ");
        int q = sc.nextInt();
        while (q-- > 0) {
            System.out.println("Enter range: ");
            int l = sc.nextInt();
            int r = sc.nextInt();

            int ans = pref[r] - pref[l - 1];

            System.out.println("Sum " + ans);

        }

        sc.close();
        // printArray(pref);
    }
}
