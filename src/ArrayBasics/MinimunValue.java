package ArrayBasics;

public class MinimunValue {
    public static void main(String[] args) {
        int arr[]= {2,4,-6,8,9};
        int n=arr.length;
        int min=arr[0];
        for(int i=0;i<n;i++) {
            if(min>arr[i]) {
                min=arr[i];
            }
        }
        System.out.println("min:"+min);

    }
}
