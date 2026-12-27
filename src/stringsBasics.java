import java.util.Scanner;

public class stringsBasics {
    static void main() {
//        String firstName = "Khushi";
//        String lastName = new String("Patel");
//        System.out.println(firstName + " " + lastName);
//        System.out.println(firstName.length());
//        System.out.println(lastName.charAt(1));
//
//       Q string is immutable
//       String str="Khushi";
//        str="Patel";
//        System.out.println(str);

        //Q comparing strings
//        String name1="Love";
//        String name2="LOVE";
//        if(name1.equalsIgnoreCase(name2)) {
//            System.out.println("Both strings are same");
//        }
//        else {
//            System.out.println("Both strings are not same");
//        }

        //Q Input strings
//        Input from nextline()
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter a string:");
//        String str=sc.nextLine();
//        System.out.println("Value of nexline: "+ str);
//
//        //input from next()
//        System.out.println("Enter a string:");
//        String str2=sc.next();
//        System.out.println("Value of next: "+ str2);

        //Q-value change to string
//        int num=123;
//        String str=String.valueOf(num);
//        //when +1 operates in int value adds
//        System.out.println(num+1);
//
//        // when+1 operates in string value concatenate
//        System.out.println(str+1);

        //Q- strings suffix and prefix
//        String str="hello this is Khushi!";
//        System.out.println(str.startsWith("Khushi"));
//        System.out.println(str.endsWith("!"));

        //Q--string chage to array
//        String str="hello this is Khushi!";
//        System.out.println(str.startsWith("Khushi"));
//        System.out.println(str.endsWith("!"));

        //Q split the strig
//        String input="my,name,is,khushi";
//        // we want input as string in arr
//        String[] words=input.split(",");
//        for(int i=0;i<words.length;i++) {
//            System.out.println(words[i]);
//        }

        //Q--old string to new string
//        String name="Khushi";
//        name=name.replace('K','L');
//        System.out.println(name);

        //Q-1 (M-1)
//        String name="Kishu";
//        char[] arr=name.toCharArray();
//        for(int i=0; i<arr.length; i++){
//            System.out.println(arr[i]+" ");
//        }
        //Q-2
//        String name="Kishu";
//        char[] arr=name.toCharArray();
//        int count=0;
//        for(int i=0;i<arr.length;i++) {
//            count++;
//        }
//            System.out.print(count);

        //Q-3
//        String name="alphabet";
//        int count=0;
//        for(int i=0;i<name.length();i++) {
//            char ch=name.charAt(i);
//            if( ch=='a'||ch=='e'||ch=='i'||ch=='o' ||ch=='u') {
//                System.out.println(ch);
//                count++;
//            }
//
//
//        }
//        System.out.println("count:"+count);

        //Q-4 rev of string
//        String name="Kishu";
//        String reverse= "";
//        int n=name.length();
//        for(int i=n-1;i>=0;i--) {
//            reverse = reverse + name.charAt(i);
//
//        }
//        System.out.println(reverse);


        //Q-5
        String name="NOON";
        String reverse= "";
        int n=name.length();
        for(int i=n-1;i>=0;i--) {
            reverse = reverse + name.charAt(i);
        }
        if(name.equals(reverse)) {
            System.out.println("String is palindrome");
        }
        else{
            System.out.println("String is not palindrome");
        }

        }

    }




