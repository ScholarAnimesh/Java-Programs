import java.util.ArrayList;
import java.util.Collections;

public class ArrayList1 {

    static void reverseList(ArrayList<Integer> list) {

        int i = 0, j = list.size() - 1;

        while (i < j) {
            Integer temp = Integer.valueOf(list.get(i));
            list.set(i, list.get(j));
            list.set(j, temp);
            i++;
            j--;
        }
    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(0);
        list.add(10);
        list.add(3);
        list.add(5);
        list.add(22);
        list.add(10);
        System.out.println("Original list: " + list);

        Collections.reverse(list);
        // reverseList(list);
        System.out.println("Reversed list: " + list);

        Collections.sort(list);
        System.out.println("Ascending order: " + list);

        Collections.sort(list, Collections.reverseOrder());
        System.out.println("Descending order: " + list);

        ArrayList<String> s = new ArrayList<>();
        s.add("Animesh");
        s.add("is");
        s.add("working");
        s.add("on");
        s.add("DSA");
        s.add("right now");

        System.out.println("Original List: " + s);

        Collections.sort(s);
        System.out.println("Sorted: " + s);
    }
}
