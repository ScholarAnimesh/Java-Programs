import java.util.Scanner;

public class Array2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n = sc.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < arr.length; i++) {
            arr[i]=sc.nextInt();
        }
        System.out.println("Array elements are");
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]+" ");
        }

        int arr_2[]=arr.clone();
        System.out.println("Copied array is:");
        for (int i = 0; i < arr_2.length; i++) {
            System.out.println(arr_2[i]+" ");
        }

        arr_2[0]=0;
        arr_2[1]=0;
        System.out.println("Original array after changing:");
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]+" ");
        }

        System.out.println("Copied arr_2 after changing:");
        for (int i = 0; i < arr_2.length; i++) {
            System.out.println(arr_2[i]+" ");
        }
        sc.close();
    }
}
