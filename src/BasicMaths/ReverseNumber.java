package BasicMaths;

public class ReverseNumber {
    static int reverseNum(int num) {
        int revNum = 0;
        while (num != 0) {
            int digit = num % 10;

            //cal rev no as per formula
            revNum = revNum * 10 + digit;

            //last digit remove krna
            num = num / 10;
        }
        return revNum;
    }

    static void main() {
        int result = reverseNum(1234);
        System.out.println(result);

    }
}
