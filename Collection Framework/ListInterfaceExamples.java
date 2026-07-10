// import java.util.ArrayList;
import java.util.*;

class ListInterfaceExamples {
    static void ArrayListExamples() {
        ArrayList<Integer> l = new ArrayList<>();
        l.add(1);
        l.add(2);
        l.add(3);
        l.add(4);
        System.out.println(l);
        System.out.println(l.get(1));

        l.set(1, 10);
        System.out.println(l);

        System.out.println(l.contains(10));
    }

    static void StackExapmle(){
        Stack<Integer> st = new Stack<>();
        st.push(3);
        st.push(6);
        System.out.println(st.peek());
        System.out.println(st.pop());
        System.out.println(st.peek());
        System.out.println(st.size());
        System.out.println(st.empty());
        System.out.println(st.isEmpty());
        System.out.println(st.contains(3));
    }

    public static void main(String[] args) {
        // ArrayListExamples();
        StackExapmle();
    }
}