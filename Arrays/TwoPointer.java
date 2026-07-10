import java.util.Scanner;

public class TwoPointer {

    static void printArray(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i] + " ");
        }
        System.out.println();
    }

    static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    // One Approach to solve this
    // static void sortZerosandOnes(int arr[])
    // {
    // int n = arr.length;
    // int zeros = 0;
    // for (int i = 0; i < n; i++) {
    // if(arr[i]==0)
    // {
    // zeros++;
    // }
    // }
    // for (int i = 0; i < n; i++) {
    // if(i<zeros){
    // arr[i]=0;
    // }else
    // {
    // arr[i]=1;
    // }
    // }
    // }

    // Second approach to solve this question..
    static void sortZerosandOnes(int arr[]) {
        int n = arr.length;
        int left = 0;
        int right = n - 1;
        while (left < right) {
            if (arr[left] == 1 && arr[right] == 0) {
                swap(arr, left, right);
                left++;
                right--;
            }

            if (arr[left] == 0) {
                left++;
            }

            if (arr[right] == 1) {
                right--;
            }
        }

    }

    static void sortArrayParity(int arr[]) {
        int n = arr.length;
        int left = 0;
        int right = n - 1;
        while (left < right) {
            if (arr[left] % 2 == 1 && arr[right] % 2 == 0) {
                swap(arr, left, right);
                left++;
                right--;
            }

            if (arr[left] % 2 == 0) {
                left++;
            }

            if (arr[right] % 2 == 1) {
                right--;
            }
        }
    }

    // For reverse any array
    static void reverseArray(int arr[]) {
        int i = 0, j = arr.length - 1;

        while (i < j) {
            swap(arr, i, j);
            i++;
            j--;
        }
    }

    static int[] sortSquare(int arr[]) {
        int n = arr.length;
        int left = 0, right = n - 1;
        int ans[] = new int[n];
        int x = 0;
        while (left <= right) {
            if (Math.abs(arr[left]) > Math.abs(arr[right])) {
                ans[x++] = arr[left] * arr[left];
                left++;
            } else {
                ans[x++] = arr[right] * arr[right];
                right--;
            }
        }
        return ans;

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
        // sortZerosandOnes(arr);
        // sortArrayParity(arr);
        int ans[] = sortSquare(arr);
        System.out.println("Sorted array: ");
        reverseArray(ans);
        printArray(ans);
    }
}