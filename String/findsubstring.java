public class findsubstring {
    public static void main(String[] args) {
        String str = "abcd";
        for (int i = 0; i <=3; i++) {
            for (int j = i; j <=4; j++) {
                System.out.println(str.substring(i, j)+" ");
            }
        }
    }
}
