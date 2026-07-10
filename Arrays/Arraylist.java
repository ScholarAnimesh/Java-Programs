import java.util.ArrayList;

public class Arraylist {
    public static void main(String[] args) {
        // Integer i = Integer.valueOf(4);
        // System.out.println(i);

        ArrayList<Integer> l1 = new ArrayList<>();
        l1.add(5);
        l1.add(7);
        l1.add(11);
        l1.add(15);
        l1.add(4);

        // System.out.println(l1.get(4));
        // for (int i = 0; i < l1.size(); i++) {
        //     System.out.println(l1.get(i));
        // }

        System.out.println(l1);

        // adding new element on any index
        l1.add(2,50);
        System.out.println(l1);

        // modifying element at index i
        l1.set(2, 100);
        System.out.println(l1);

        // remove element at index i 
        l1.remove(1);
        System.out.println(l1);

        // removing any element e
        l1.remove(Integer.valueOf(100));
        System.out.println(l1);

        // checking if an element present in arraylist.
        boolean ans = l1.contains(Integer.valueOf(11));
        System.out.println(ans);

    }
}
