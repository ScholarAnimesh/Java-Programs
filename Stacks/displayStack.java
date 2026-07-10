import java.util.Stack;

public class displayStack {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(20);
        st.push(23);
        st.push(90);
        st.push(5);
        // System.out.println(st);

        Stack<Integer> rt = new Stack<>();
        while (st.size() > 0) {
            // int x=st.pop();
            rt.push(st.pop());
        }

        while (rt.size() > 0) {
            int x = rt.pop();
            System.out.print(x + " ");
            st.push(x);
        }
    }
}
