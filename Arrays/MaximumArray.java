public class MaximumArray {
    
    public static void main(String args[]){
        int arr[]= {6,9,8,1,3,5,11};
        int ans = 0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>ans)
            {
                ans = arr[i];
            }
        }
    System.out.println(ans);
    }
}
