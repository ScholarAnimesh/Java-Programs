import java.util.Scanner;

public class Bowler {
    public static void main(String[] args) {
        int n;
        int total=0;
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        Scanner sc = new Scanner(System.in);
        boolean exit = false;
        String YesNo;
        while(!exit)
        {
            int choice;
            System.out.println("Enter your choice:");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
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
                System.out.print("===================================================================");
                System.out.println("===================================================================");
                for(int i=1;i<=n;i++)
                {
                    System.out.print("Game score "+i+": "+arr[i]+"\t");   
                }
                System.out.println("\n");
                for(int i=1;i<=n;i++)
                {
                    total = total+arr[i];
                }
                int average = total/6;
                System.out.println("Average score for bowler:"+average+"\n");
               for (int i = 1; i < 6; i++) 
                {
                    if (arr[i] > max) {
                        max = arr[i];
                    }
                    if (arr[i] < min) {
                        min = arr[i];
                    }
                }
                System.out.println("High score for bowler: "+max+"\n");
                System.out.println("Low score for bowler: "+min+"\n");
                // break;
                case 2:
                System.out.println("Would you like to another set of bowlers score?");
                System.out.println("Please enter 'Yes' to continue and 'No' to exit.");
                YesNo = sc.nextLine();
                if(YesNo=="N"||YesNo=="n")
                {
                    exit = true;
                }
                break;
                default:
                    System.out.println("You entered wrong choice.");
                    break;
            }
        }
        

    }
}
