package Methods;

import java.util.Scanner;

public class AddNumber {
    static int add(int a, int b) {
        int ans = a + b;
        return ans;
    }

    static void main() {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int Ans = add(a, b);
        System.out.println(Ans);

    }
}
