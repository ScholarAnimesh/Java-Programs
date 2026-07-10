import java.util.Scanner;

public class Ques {
    public static void main(String[] args) {
        int n;
        int total=0;
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of bowlers:");
        n = sc.nextInt();
        int[] arr= new int[10];
        for(int i =1;i<=n;i++)
        {
            arr[i] = sc.nextInt();
            System.out.println("Please enter score of Game "+i+": "+arr[i]);
            
            if (arr[i]>0 && arr[i]<300) {
                System.out.println();
            } else {
                System.out.println("Invalid choice:");
            }
        }
        for(int i=1;i<=n;i++)
        {
            System.out.print("Game score "+i+":"+arr[i]+"\t");
        }
       System.out.println("\n");
        for(int i=1;i<=n;i++)
        {
            total = total+arr[i];
        }
        int average = total/6;
        System.out.println("The average is:"+average);
       for (int i = 1; i < 6; i++) 
        {
            if (arr[i] > max) {
                max = arr[i];
            }
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        System.out.println("Maximum is: "+max);
        System.out.println("Minimum is: "+min);

    }
}
