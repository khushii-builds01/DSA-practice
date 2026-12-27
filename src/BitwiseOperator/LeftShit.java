package BitwiseOperator;

//      Basics
//       int a=5;
//        int b=6;
//        System.out.println(a&b);
//        System.out.println(a|b);
//        System.out.println(a^b);

public class LeftShit {
    static void main() {
        int n=5;
        for(int i=0;i<=34; i++){ // there will be a time when no 1 left present in bit,then 0 ans ayega
            n=n<<1;
            System.out.println(n);
        }

    }
}
