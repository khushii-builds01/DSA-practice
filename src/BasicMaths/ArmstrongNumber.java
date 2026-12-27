package BasicMaths;

public class ArmstrongNumber {
    static boolean isArmstrongNo(int num) {
        int sum = 0;
        int original = num;
        while (num != 0) {
            int digits = num % 10;
            int cubeOfDigits = digits * digits * digits;
            sum = sum + cubeOfDigits;

            //remove last digit
            num = num / 10;
        }
        if (sum == original) {
            return true;
        } else {
            return false;
        }
    }

    static void main() {
        System.out.print(isArmstrongNo(290));

    }
}
