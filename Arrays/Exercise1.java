class Animesh {
    // Sum of elements of aaray.
    void sum() {
        int arr[] = { 1, 5, 7, 3 };
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        System.out.println("Sum of all elements of array are:" + sum);
    }

    // Maximum element in array.
    void maxElement() {
        int arr[] = { 10, 5, 3, 15, 18, 1 };
        int ans = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > ans) {
                ans = arr[i];
            }
        }
        System.out.println("Maximum elemnt in array is:" + ans);
    }

    // Searching element in array
    void search() {
        int arr[] = { 1, 2, 4, 5, 10, 20, 3 };
        int element = 5;
        int ans = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]==element) {
                ans = i;// index starts from zero so adding one to it.
                break;
            }
        }
        if (ans == -1) {
            System.out.print("Not found");
        } else {
            System.out.printf("Element "+element+ " Found at index "+ans);
        }
    }
}

public class Exercise1 {
    public static void main(String[] args) {
        Animesh obj = new Animesh();
        // obj.sum();
        // obj.maxElement();
        obj.search();
    }
}
