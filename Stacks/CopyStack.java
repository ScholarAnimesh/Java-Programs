import java.util.Scanner;
import java.util.Stack;

public class CopyStack {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> st  = new Stack<>();
        int n;
        System.out.println("Enter the number of element you want to insert: ");
        n = sc.nextInt();
        System.out.println("Enter the elements:" );
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            st.push(x);
        }
        System.out.println(st);

        Stack<Integer> gt =new Stack<>();
        while(st.size()>0)
        {
            int k = st.peek();
            gt.push(k);
            st.pop();
        }
        System.out.println(gt);

        Stack<Integer> rt =new Stack<>();
        while(gt.size()>0)
        {
            int k = gt.peek();
            rt.push(k);
            gt.pop();
        }
        System.out.println(rt);
    }
}
