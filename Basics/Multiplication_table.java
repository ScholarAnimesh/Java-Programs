import java.util.Scanner;

public class Multiplication_table {
    public static void main(String[] args) {
        int n;
        Scanner sc = new Scanner(System.in);
        System.out.println("Input the number:");
        n = sc.nextInt();
        for (int i = 1; i <= 10; i++) {
            System.out.println(n+" * "+i+" = "+(n*i));
        }
    }
    
}
