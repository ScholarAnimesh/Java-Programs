import java.util.Scanner;

public class RepeatedValue {

    static int firstRepeatingNumber(int arr[]) {
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if(arr[i]==arr[j])
                {
                    return arr[i];
                }
            }
        }
        return -1;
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
        System.out.println("First Repeating number: "+firstRepeatingNumber(arr));

        sc.close();
    }

}
