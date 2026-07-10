import java.util.Scanner;

public class Transpose {

    static void printArray(int arr[][]) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.println(arr[i][j] + " ");
            }
            System.out.println();
        }
    }

    static int[][] findTranspose(int arr[][],int r,int c)
    {
        int ans[][]= new int[c][r];
        for (int i = 0; i < c; i++) {
            for (int j = 0; j < r; j++) {
                ans[i][j]=arr[j][i];
            }
        }
        return ans;
    }

    static void transposeInPlace(int arr[][],int r,int c)
    {
        for (int i = 0; i < c; i++) {
            for (int j = i; j < r; j++) {
                int temp=arr[i][j];
                arr[i][j]=arr[j][i];
                arr[j][i]=temp;
            }
        }
    }

    static void reverseArray(int arr[])
    {
        int i=0,j=arr.length-1;
        while(i<j){
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
    }

    static void rotate(int arr[][],int n)
    {
        transposeInPlace(arr, n, n);// transpose of matrix.

        //reverse
        for (int i = 0; i < n; i++) {
            reverseArray(arr[i]);
        }
    }

    static int[][] pascal(int n)
    {
        int ans[][]=new int[n][];
        for (int i = 0; i < n; i++) {
            ans[i]=new int[i+1];

            ans[i][0]=ans[i][i]=1;
            for (int j = 1; j < i; j++) {
                ans[i][j]=ans[i-1][j]+ans[i-1][j-1];
            }
        }
        return ans;
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n: ");
        int r = sc.nextInt();
        int ans[][]=pascal(r);
        printArray(ans);

        // System.out.println("Enter columns: ");
        // int c = sc.nextInt();
        // int a[][] = new int[r][c];
        // System.out.println("Enter " + r * c + " elements: ");
        // for (int i = 0; i < r; i++) {
        //     for (int j = 0; j < c; j++) {
        //         a[i][j] = sc.nextInt();
        //     }
        // }
        // System.out.println("Input matrix: ");
        // printArray(a);
        // rotate(a, c);
        // System.out.println("Transpose of matrix: ");
        // int ans[][]=findTranspose(a, r, c);
        // printArray(ans);
        // transposeInPlace(a, r, c);
        // printArray(a);

        sc.close();

    }
}
