public class SearchArray {
    public static void main(String[] args) {
        int arr[] = { 1, 3, 5, 7, 3, 11, 10 };
        int element = 3;
        int ans = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == element) {
                ans = i;
                break;
            }
        }
        if (ans == -1) {
            System.out.println("Not found");
        } else {
            System.out.println("Element " + element + " found at index " + ans);
        }
    }
}
