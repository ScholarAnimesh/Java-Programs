public class SwappingofNumber {
    public static void main(String[] args) {
        int x =10;
        int y= 20;
        int temp;
        System.out.println("Before swapping :"+x+" , "+y);
        temp =x;
        x=y;
        y=temp;
        System.out.println("After swapping :"+x+" , "+y);
    }
}
