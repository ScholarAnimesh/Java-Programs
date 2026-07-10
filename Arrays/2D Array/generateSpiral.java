import java.util.Scanner;

public class generateSpiral {
    static void printMatrix(int arr[][]) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.println(arr[i][j] + " ");
            }
            System.out.println();
        }
    }

    static int[][] generateSpiralMatrix(int n) {
        int a[][] = new int[n][n];
        int topRow = 0, bottomRow = n - 1, leftCol = 0, rightCol = n - 1;
        int curr = 1;
        while (curr <= n * n) {
            // topRow-> leftCol to rightCol
            for (int j = leftCol; j <= rightCol && curr < n * n; j++) {
                a[topRow][j] = curr;
                curr++;
            }
            topRow++;

            // rightCol->topRow to BottomRow
            for (int i = topRow; i <= bottomRow && curr < n * n; i++) {
                a[i][rightCol] = curr;
                curr++;
            }
            rightCol--;

            // bottomRow-> rightCol to leftCol

            for (int k = bottomRow; k >= leftCol && curr < n * n; k--) {
                a[bottomRow][k] = curr;
                curr++;
            }
            bottomRow--;

            // leftCol -> bottomRow to topRow
            for (int i = bottomRow; i >= topRow && curr < n * n; i--) {
                System.out.println(a[i][leftCol]);
                curr++;
            }
            leftCol++;
        }
        return a;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n: ");
        int n = sc.nextInt();
        int matrix[][] = generateSpiralMatrix(n);
        printMatrix(matrix);
    }
}
