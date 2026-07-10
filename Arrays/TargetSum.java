import java.util.Scanner;

public class TargetSum {
    static int pairSum(int arr[], int target) {
        int n = arr.length;
        int ans = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] + arr[j] == target) {
                    ans++;
                }
            }
        }
        return ans;
    }

    static int triplet(int arr[], int target) {
        int n = arr.length;
        int ans = 0;
        for (int i = 1; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                for (int k = j + 1; k <= n; k++) {
                    if (arr[i] + arr[j] + arr[k] == target)
                        ans++;
                }
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array");
        int N = sc.nextInt();
        int[] arr = new int[N];
        System.out.println("Enter elements in an array "); 
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter the sum you want to find: ");
        int T = sc.nextInt();
        // calling method here and printing result
        System.out.println(pairSum(arr, T));

        sc.close();
    }

}
