import java.util.Scanner;

public class MultiDimensionalArray {

    static void printArray(int arr[][]) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.println(arr[i][j] + " ");
            }
            System.out.println();
        }
    }

    static void add(int a[][],int r1, int c1,int b[][],int r2,int c2)
    {
        if(r1!=r2||c1!=c2)
        {
            System.out.println("Wrong input.");
            return;
    }
    int sum[][]= new int[r1][c1];
    for (int i = 0; i < r1; i++) {
        for (int j = 0; j < c1; j++) {
            sum[i][j]=a[i][j]+b[i][j];
        }
    }
    printArray(sum);
}

    public static void main(String[] args) {
        // int arr[][]= new int[3][3];
        // int arr[][]={{1,5,6},{2,4,8},{3,6,9}};
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter rows: ");
        int r1 = sc.nextInt();
        System.out.println("Enter columns: ");
        int c1 = sc.nextInt();

        int a[][] = new int[r1][c1];
        System.out.println("Enter " + r1 * c1 + " elements: ");
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter rows: ");
        int r2 = sc.nextInt();
        System.out.println("Enter columns: ");
        int c2 = sc.nextInt();

        int b[][] = new int[r1][c1];
        System.out.println("Enter " + r1 * c1 + " elements: ");
        for (int i = 0; i < r2; i++) {
            for (int j = 0; j < c2; j++) {
                b[i][j] = sc.nextInt();
            }
        }

        System.out.println("Matrix 1:");
        printArray(a);
        System.out.println("Matrix 2: ");
        printArray(b);

        System.out.println("Sum of matrixes");
        add(a, r1, c1, b, r2, c2);
        // printArray(arr);
        sc.close();
    }
}
