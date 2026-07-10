public class StringWordReverse {
    public static void main(String[] args) {
        String str = "I am a student.";
        String ans = "";
        StringBuilder s = new StringBuilder("");
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch != ' ') {
                sb.append(ch);
            } else {
                sb.reverse();
                ans += sb;
                ans += "";
                sb = new StringBuilder("");
            }
        }
        System.out.println(ans);
    }
}
