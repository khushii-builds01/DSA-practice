//import java.util.Scanner;
//
//public class conditionals{
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        System.out.println("enter your age: ");
//        int age = sc.nextInt();
//
//        if (age >= 18) {
//            System.out.println("eligible for vote");
//        } else {
//            System.out.println("not eligible for vote");
//        }
//    }
//}


import java.util.Scanner;

 public class conditionals {
     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//
//         System.out.println("enter english marks: ");
//         int English = sc.nextInt();
//
//         System.out.println("enter maths marks: ");
//         int Maths= sc.nextInt();
//
//         System.out.println("enter english marks: ");
//         int Science = sc.nextInt();
//
//         int total=(English+Maths+Science);
//         double percentage = total/3.0 ;
//         System.out.println("total percentage: " +percentage + "%");
//
//
//     }
// }

         Scanner sc = new Scanner(System.in);
         System.out.println("Enter lower case :");
         char ch = sc.next().charAt(0);

         char upper = Character.toUpperCase(ch);
         System.out.println("UpperCase :" + upper);
     }
 }







