package Strings;

public class ComparingStrings {
    public static void main(String[] args) {
        String name1="Love";
        String name2="LOVE";
        if(name1.equalsIgnoreCase(name2)) {
            System.out.println("Both strings are same");
        }
        else {
            System.out.println("Both strings are not same");
        }

    }
}
