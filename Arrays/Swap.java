import java.util.Scanner;

public class Swap {

    // static void swap(int a,int b)
    // {
    // System.out.println("Original values before swap");
    // System.out.println("a: " +a);
    // System.out.println("b: "+b);

    // // int temp=a;
    // // a=b;
    // // b=temp;

    // a=a+b; //swapping by using addition and substraction.
    // b=a-b;
    // a=a-b;

    // System.out.println("Values after swap");
    // System.out.println("a: " +a);
    // System.out.println("b: "+b);
    // }

    static void printArray(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i] + " ");
        }
    }

    // static int[] reverseArray(int arr[]) {
    // int n = arr.length;
    // int ans[] = new int[n];
    // int j = 0;
    // // traversing array in reverse direction.
    // for (int i = n - 1; i >= 0; i--) {
    // ans[j++] = arr[i];
    // }
    // return ans;
    // }

    // reverse array in place.

    // static void swapInArray(int arr[], int i, int j) {
    //     int temp = arr[i];
    //     arr[i] = arr[j];
    //     arr[j] = temp;
    // }

    // static void reverseArray(int arr[]) {
    //     int i = 0, j = arr.length - 1;

    //     while (i < j) {
    //         swapInArray(arr, i, j);
    //         i++;
    //         j--;
    //     }
    // }

    // static int[] rotateArray(int arr[], int k) {
    //     int n = arr.length;
    //     k = k % n;
    //     int ans[] = new int[n];
    //     int j = 0;

    //     for (int i = n - k; i < n; i++) {
    //         ans[j++] = arr[i];
    //     }

    //     for (int i = 0; i < n - k; i++) {
    //         ans[j++] = arr[i];
    //     }
    //     return ans;
    // }
        

    static void swap(int[] arr, int i, int j) {
        int temp  =arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }

    static void reverse(int arr[],int i,int j)
    {
        while(i<j)
        {
            swap(arr, i,j);
            i++;
            j--;
        }
    }


    static void rotateInPlace(int arr[],int k)
    {
        int n = arr.length;
        k=k%n;
        reverse(arr,0,n-k-1);
        reverse(arr,n-k,n-1);
        reverse(arr,0,n-1);
    }

    public static void main(String[] args) {

        int arr[] = { 1, 2, 3, 4, 5, 6 };
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter k:");
        int k = sc.nextInt();

        System.out.println("Original array:");
        printArray(arr);
        System.out.println("Array after rotation: ");
        rotateInPlace(arr, k);
        printArray(arr);
        // printArray(ans);
        // int ans[]=rotateArray(arr, k);
        // reverseArray(arr);
        // printArray(arr);
        // int a = 9;
        // int b = 3;
        // int ans[] = reverseArray(arr);
        // swap(a, b);
        sc.close();
    }
}
