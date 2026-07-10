import java.util.Scanner;

public class SecondMax {

    static int findMax(int arr[])
    {
        int mx= Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>mx){
                mx=arr[i];
            }
        }
        return mx;
    }
    static int findSecondMax(int arr[])
    {
        int mx = findMax(arr);

        for (int i = 0; i < arr.length; i++) {
            if(arr[i]==mx){
            arr[i]=Integer.MIN_VALUE;
            }
        }
        int SecondMax = findMax(arr);

        return SecondMax;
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
        
        System.out.println("Second Max: "+findSecondMax(arr));
        sc.close();
    }

}
