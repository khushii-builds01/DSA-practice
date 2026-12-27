package ArrayBasics;

import java.util.Scanner;

public class InputInArray {
    public static void main(String[] args) {
        int arr[] = new int[5];
        Scanner sc = new Scanner(System.in);
        int n = arr.length;
        //input
        for (int i = 0; i <= n - 1; i++) {
            System.out.println("provide input for index: " + i);
            arr[i] = sc.nextInt();
        }
        System.out.print("Your array contains:");
        for (int val : arr) {
            System.out.println(val);
        }

    }
}

