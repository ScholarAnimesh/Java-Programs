import java.util.*;
public class basicStl{
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        q.add(3);
        q.add(5);
        q.add(7);
        System.out.println(q);
        System.out.println(q.size());
        System.out.println(q.contains(5));
        q.remove();
        System.out.println(q);
        System.out.println(q.element());
        System.out.println(q.peek());

    }
}