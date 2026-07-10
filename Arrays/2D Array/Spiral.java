import java.util.Scanner;

public class Spiral {

    static void printMatrix(int arr[][]) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.println(arr[i][j] + " ");
            }
            System.out.println();
        }
    }

    static void printSpiralOrder(int a[][],int r,int c)
    {
        int topRow=0,bottomRow=r-1,leftCol=0,rightCol=c-1;
        int totalElments= 0;
        while(totalElments<r*c)
        {
            // topRow-> leftCol to rightCol
            for (int j = leftCol; j <= rightCol && totalElments<r*c; j++) {
                System.out.println(a[topRow][j]+" ");
                totalElments++;
            }
            topRow++;

            // rightCol->topRow to BottomRow
            for (int i = topRow; i <= bottomRow && totalElments<r*c; i++) {
                System.out.println(a[i][rightCol]+" ");
                totalElments++;
            }
            rightCol--;

            // bottomRow-> rightCol to leftCol

            for (int k = bottomRow; k >=leftCol && totalElments<r*c; k--) {
                System.out.println(a[bottomRow][k]);
                totalElments++;
            }
            bottomRow--;

            // leftCol -> bottomRow to topRow
            for (int i = bottomRow; i >=topRow && totalElments<r*c; i--) {
                System.out.println(a[i][leftCol]);
                totalElments++;
            }
            leftCol++;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter row: ");
        int r = sc.nextInt();
        System.out.println("Enter columns: ");
        int c = sc.nextInt();
        int a[][] = new int[r][c];
        System.out.println("Enter " + r * c + " elements: ");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                a[i][j] = sc.nextInt();
            }
        }
        System.out.println("Input matrix is: ");
        printMatrix(a);

        System.out.println("Spiral Order: ");
        printSpiralOrder(a,r,c);
    }
}
