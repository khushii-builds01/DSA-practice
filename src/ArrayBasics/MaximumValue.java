package ArrayBasics;

public class MaximumValue {
    public static void main(String[] args) {
        int arr[]= {10,20,80,60,};
        int n=arr.length;
        int max=0; // int max= arr[0]
        for(int i=0;i<n;i++) {
            if (arr[i] > max) {
                //update
                max = arr[i];
            }
        }

        System.out.print("maximum is :"+max);

    }
}
