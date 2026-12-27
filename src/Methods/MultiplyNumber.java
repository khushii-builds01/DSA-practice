package Methods;

import java.util.Scanner;

public class MultiplyNumber {
    static int multiply(int a, int b){
        return a*b;
    }
    static void main() {
        Scanner sc= new Scanner(System.in);
        int a= sc.nextInt();
        int b= sc.nextInt();
        System.out.println(multiply(a,b));

    }
}
