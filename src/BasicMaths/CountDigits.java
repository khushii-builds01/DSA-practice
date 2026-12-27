package BasicMaths;

public class CountDigits {
    static int countDigits(int num) {
        int count = 0;
        while (num != 0) {
            int digit = num % 10;
            count++;

            //remove last digit
            num = num / 10;
        }
        return count;
    }

    static void main() {
        int num = 2345;
        int ans = countDigits(num);
        System.out.println(ans);

    }
}
