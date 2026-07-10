class Animesh extends RuntimeException
{
    Animesh()
    {
        System.out.println("Animesh chacha ji exception pass ");
    }
}
public class primenumber {
    
public static void main(String[] args) {
    int AGE=18;
    if(AGE>17)
    {
        throw Animesh();
    }
}
}

