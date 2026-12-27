package BasicMaths;

public class PrimeOrNot {
    static boolean isPrimeOrNot(int num) {
        for (int i = 2; i <= num - 1; i++) { // (int i=2; i*i<=n;i++) for faster execution
            if (num % i == 0) {
                return false;
            }
        }
        //yhn tk aaye means kahi pe bhi divide krne pe zero ni aaya
        return true;
    }

    static void main() {
        int num = 7;
        System.out.print(isPrimeOrNot(num));

    }
}
