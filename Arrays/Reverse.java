import java.util.Scanner;

public class Reverse {
    // static void reverseArray(int arr[],int n)
    // {
    // int a = 0;
    // int b =n-1;
    // while(a<b)
    // {
    // int temp = arr[a];
    // arr[a]=arr[b];
    // arr[b]=arr[temp];
    // a++;
    // b--;
    // }
    // }

    static int[] findreverseArray(int arr[]) {
        int n = arr.length;
        int ans[] = new int[n];
        int j = 0;
        // traversing array in reverse direction.
        for (int i = n - 1; i >= 0; i--) {
            ans[j++] = arr[i];
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter the elements of array:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        int[] ans = findreverseArray(arr);
        System.out.println("Reverse is: " + ans);
    }
}
