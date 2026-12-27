package BasicMaths;

//find greatest commom factor
public class FindGCD {
    static int getGCD(int a, int b) {
        //GCD (a,b)= gcd(a, a%b)
        while (b != 0) {
            int oldValueOFb = b;
            b = a % b;
            a = oldValueOFb;
        }
        // jb b=0 hoga a ki place pe GCD ki value hogi
        int ans = a;
        return ans;
    }

    static void main() {
        System.out.println(getGCD(18, 12));

    }
}
