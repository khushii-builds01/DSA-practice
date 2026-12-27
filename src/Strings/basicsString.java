package Strings;

public class basicsString {
    public static void main(String[] args) {
        String firstName = "Khushi";
        String lastName = new String("Patel");
        System.out.println(firstName + " " + lastName);
        System.out.println(firstName.length());
        System.out.println(lastName.charAt(1));

        //Q string is immutable
        String str="Khushi";
        str="Patel";
        System.out.println(str);

    }
}
