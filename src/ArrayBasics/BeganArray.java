package ArrayBasics;

public class BeganArray {

    public static void main(String[] args) {

        // Declaration
        int arr[];

        // Allocation
        arr = new int[5];

        // Initialization
        int brr[] = {20, 30, 40};

        int n = brr.length;

        // For-each loop
        for (int val : brr) {
            System.out.println(val);
        }

        // Normal for loop
        for (int index = 0; index < n; index++) {
            System.out.println(brr[index]);
        }
    }
}