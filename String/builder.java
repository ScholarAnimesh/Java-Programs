public class builder {
    public static void main(String[] args) {
        StringBuilder str = new StringBuilder("Hello");
        // str.append("World");
        // System.out.println(str);
        // str.setCharAt(0,'m');
        // System.out.println(str);

        // str.insert(2, 'y');
        // System.out.println(str);

        // str.deleteCharAt(0);
        // System.out.println(str);

        str.reverse();
        System.out.println(str);

        str.delete(2, 4);
        System.out.println(str);


    }
}
