class ArrayExa2 {
    void ADD() {
        int[] arr = { 10, 12, 15 };
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }
        System.out.println("The sum of array is:" + sum);

    }
}

public class ArraySum {
    public static void main(String[] args) {
        ArrayExa2 S1 = new ArrayExa2();
        S1.ADD();
    }

}
