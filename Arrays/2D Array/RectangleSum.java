import java.util.Scanner;

public class RectangleSum {
    
    // Brute force method
    // static int findSum(int matrix[][],int l1, int r1,int l2,int r2)
    // {
    //     int sum=0;
    //     for (int i = l1; i <= l2; i++) {
    //         for (int j = r1; j <= r2; j++) {
    //             sum+=matrix[i][j];
    //         }
    //     }
    //     return sum;
    // }

    static void findPrefixSumMatrix(int matrix[][])
    {
        int r = matrix.length;
        int c = matrix[0].length;
        // traversing matrix to find the row wise prefix sum.
        for (int i = 0; i < r; i++) {
            for (int j = 1; j < c; j++) {
                matrix[i][j]+=matrix[i][j-1];
            }
        }
    }

    static int findSum2(int matrix[][],int l1, int r1,int l2,int r2){
        int sum=0;
        findPrefixSumMatrix(matrix);
        for (int i = l1; i <= l2; i++) {
            if(r1>=1)
                sum += matrix[i][r2]-matrix[i][r1-1];
            else
                sum+=matrix[i][r2];
        }
        return sum;
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n: ");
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
        System.out.println("Enter value of l1 r1 l2 r2");
        int l1 = sc.nextInt();
        int r1 = sc.nextInt();
        int l2 = sc.nextInt();
        int r2 = sc.nextInt();
        // System.out.println(findSum(a, l1, r1, l2, r2));
        System.out.println(findSum2(a, l1, r1, l2, r2));
    }
}
