import java.util.Scanner;

public class Occurence {

    static boolean isSorted(int arr[]) {
        boolean check = true;

        for (int i = 1; i < arr.length; i++) {
            if ((arr[i]) < arr[i - 1]) {
                check = false;
                break;
            }
        }
        return check;
    }

    static int lastOccurence(int arr[], int x) {
        // Your code here
        int lastindex = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) {
                lastindex = i;
            }
        }
        return lastindex;

    }

    static int CountOccurence(int arr[], int x) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array");
        int n = sc.nextInt();
        int a1[] = new int[n];
        System.out.print("Enter elements in an array : ");
        for (int j = 0; j < a1.length; j++) {
            a1[j] = sc.nextInt();
        }
        System.out.println("");
        // System.out.println("enter element to be searched:");
        // int x = sc.nextInt();
        // System.out.println("Count of x is : "+CountOccurence(a1, x));
        // System.out.println("Last Occurence of x is : " + lastOccurence(a1, x));
        System.out.println("Is Sorted: "+isSorted(a1));

        sc.close();
    }
}
