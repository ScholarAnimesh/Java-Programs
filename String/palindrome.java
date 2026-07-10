public class palindrome {
    public static void main(String[] args) {
        String str = "abcdcba";
        StringBuilder s = new StringBuilder(str);
        s.reverse();
        String a =s+"";
        if(str.equals(a))
        {
            System.out.println("Palindrome");   
        }
        else{
            System.out.println("Not palindrome.");
        }
    }
}
