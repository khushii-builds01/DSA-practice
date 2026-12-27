package BasicMaths;

//Accah q hai
public class AllPrime {
    static boolean isPrimeOrNot(int num) {
        for (int i = 2; i <= num - 1; i++) { // (int i=2; i*i<=n;i++) for faster execution
            if (num % i == 0) {
                return false;
            }
        }
        //yhn tk aaye means kahi pe bhi divide krne pe zero ni aaya
        return true;
    }

    static boolean printAllprimes(int n) {
        for (int num = 2; num <= n; num++) {
            boolean isPrime = isPrimeOrNot(num);
            if (isPrime == true) {
                System.out.println(num);
            }
        }
        return true;

    }

    static void main(){
        System.out.println(printAllprimes(8));
    }
}


