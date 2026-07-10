class ArrayExample{
    void demoArray(){
        int[] age = new int[4];
        double[] weight = new double[4];
        String[] name = new String[4];

        age[0]= 34;
        age[1]= 39;
        age[2]= 40;
        age[3]= 35;

        // weight[0]=23.4;
        // weight[1]=33.4;
        // weight[2]=43.4;
        // weight[3]=53.4;

        // System.out.println(age[0]);
        // System.out.println(age[1]);
        // System.out.println(age[2]);
        // System.out.println(age[3]);

        for(int i=0;i<3;i++)
        {
            System.out.println(age[i]);
        }
    }
}

public class ArraysExa1 {
    public static void main(String[] args) {
        ArrayExample obj = new ArrayExample();
        obj.demoArray();
    }
}
