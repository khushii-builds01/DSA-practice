package BasicMaths;

public class Lcm {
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

    static int getLCM(int a, int b) {
        //gcd(18,12)
        int gcd = getGCD(a, b);

        //prod(a*b)=216
        int prod = a * b;

        int LCM = prod / gcd;
        return LCM;
    }

    static void main() {
        System.out.println(getLCM(18, 12));

    }
}
