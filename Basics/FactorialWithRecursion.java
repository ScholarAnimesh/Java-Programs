public class FactorialWithRecursion {
    public static int fact(int x) {
        if (x > 0) {
            return x * fact(x - 1);
        } else {
            return 1;
        }
    }

    public static void main(String[] args) {
        int result = fact(5);
        System.out.println("Factorial is:" + result);
    }
}
