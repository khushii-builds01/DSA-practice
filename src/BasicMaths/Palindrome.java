package BasicMaths;

// Palindrome or not
public class Palindrome {
    static int reverseNum(int num) {
        int revNum = 0;

        while (num != 0) {
            int digit = num % 10;
            revNum = revNum * 10 + digit;
            num = num / 10;
        }

        return revNum;
    }

    static void checkPalindrome(int num) {
        int reversedNum = reverseNum(num);

        if (num == reversedNum) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }

    static void main() {
        checkPalindrome(121);

    }
}
