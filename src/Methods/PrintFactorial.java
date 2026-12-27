package Methods;

import java.util.Scanner;

public class PrintFactorial {
    static void PrintFactorial(int n){
        if(n<0){
            System.out.println("Invalid number");
            return;
        }
        //loop
        int factorial=1;
        for(int i=n; i>=1; i--) {
            factorial = factorial * i;
        }
        System.out.println(factorial);
        return;

    }
    static void main() {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        PrintFactorial(n);
    }
}


