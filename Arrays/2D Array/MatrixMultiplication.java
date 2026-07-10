import java.util.Scanner;

public class MatrixMultiplication {

    static void printArray(int arr[][]) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.println(arr[i][j] + " ");
            }
            System.out.println();
        }
    }

    static void multiply(int a[][], int r1, int c1, int b[][], int r2, int c2) {
        if (c1 != r2) {
            System.out.println("Multiplication not possible.");
            return;
        }

        int mul[][] = new int[r1][c2];
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c2; j++) {

                for (int k = 0; k < c1; k++) {
                    mul[i][j] += a[i][k] * b[k][j];

                }
            }
        }

        System.out.println("Multiplication of two matrices: ");

        printArray(mul);

    }

    public static void main(String[] args) {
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

        int b[][] = new int[r2][c2];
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

        multiply(a, r1, c1, b, r2, c2);

        sc.close();
    }
    
}
