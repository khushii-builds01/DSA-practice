package BasicMaths;

public class PrintDigits {
    static void printDigits(int num) {
        //agr num=0 hogya process ruk jayega
        //num!=0 hoga toh process chlta rhega
        while (num != 0) {
            int digit = num % 10;
            System.out.println(digit);

            // last digit remove
            num = num / 10;
        }
    }

    static void main() {
        int num = 1234;
        printDigits(num);

    }
}

