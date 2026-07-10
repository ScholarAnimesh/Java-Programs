import java.util.Stack;

public class BasicsStack{
    public static void main(String[] args) {
        // int arr[] = new int[5];
        Stack<Integer> st=new Stack<>();
        st.push(1);
        st.push(20);
        st.push(23);
        st.push(90);
        st.push(5);
        System.out.println(st);

        //peek
        System.out.println(st.peek());

        st.pop();
        System.out.println(st.pop());

        System.out.println(st.size());


    }
}