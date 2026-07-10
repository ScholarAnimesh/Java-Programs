import java.util.Stack;

public class Experiment1 {
    public static void main(String[] args) {
        int arr[] = new int[10];
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(20);
        st.push(23);
        st.push(29);
        // int top=-1;
        // peek
        System.out.println(st);

        if (st.isEmpty()) {
            System.out.println("Stack is empty");
        } else {
            System.out.println("Elements are in stack.");
        }

        // st.pop();
        // System.out.println(st.pop());
        // System.out.println(st.size());
        if (st.peek() != -1) {
            System.out.println("Top element is: " + st.peek());
        } else {
            System.out.println("Stack is empty.");
        }

        // st.pop();
        System.out.println("Poped element: " + st.pop());

        System.out.println("Top element: " + st.peek());
    }
}
