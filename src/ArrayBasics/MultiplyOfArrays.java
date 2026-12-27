package ArrayBasics;

public class MultiplyOfArrays {
    public static void main(String[] args) {
        int arr[]= {10,20,30,40};
        int n=arr.length;
        int multiply=1;
        for(int i=0; i<=n-1; i++){
            multiply= multiply*arr[i];
        }
        System.out.println("multiply:"+multiply);

    }
}
