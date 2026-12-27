package Strings;

import java.util.Scanner;

public class StringInputFromUser {
    public static void main(String[] args) {
        //Input from nextline()
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string:");
        String str=sc.nextLine();
        System.out.println("Value of nexline: "+ str);

        //input from next()
        System.out.println("Enter a string:");
        String str2=sc.next();
        System.out.println("Value of next: "+ str2);

    }
}
