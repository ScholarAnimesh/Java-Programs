class ArrayExample {
    
    void multiArrays()
    {
        int arr[][]={{1,2,3},{4,5,6}};

        // System.out.println(arr[0][0]);
        // System.out.println(arr[0][1]);
        // System.out.println(arr[0][2]);

        // System.out.println(arr[1][0]);
        // System.out.println(arr[1][1]);
        // System.out.println(arr[1][2]);

        // System.out.println(arr[2][0]);
        // System.out.println(arr[2][1]);
        // System.out.println(arr[2][2]);
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.println(arr[i][j]);
            }
            System.out.println("\n");
        }

        System.out.println("Length is:");
        System.out.println(arr.length);
    }
    
    void demoArrays() {
        int ages[] = new int[5];
        ages[1] = 20;
        ages[3] = 21;
        ages[2] = 22;

        System.out.println(ages[1]);
        System.out.println(ages[2]);
        System.out.println(ages[3]);
    }
}

public class Array1 {
    public static void main(String[] args) {
        ArrayExample obj = new ArrayExample();
        // obj.demoArrays();
        obj.multiArrays();
    }
}
