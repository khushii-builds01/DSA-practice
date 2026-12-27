package BasicMaths;

public class SumOfDigits {
    static int sumDigits(int num) {
        int sum = 0;
        while (num != 0) {
            int digit = num % 10;
            sum = sum + digit;

            //remove last digit
            num = num / 10;
        }
        return sum;
    }

    static void main() {
        int num = 2345;
        int ans = sumDigits(num);
        System.out.println(ans);

    }
}
