package BasicMaths;

public class CheckPerfectnumber {
    static boolean checkPerfectNo(int num) {
        int sum = 1;
        for (int i = 2; i * i <= num; i++) {
            // i ne agr num ko perfect;y divide kr diya toh factor pair bnenge
            if (num % i == 0) {
                // 1st factor=i
                int Firstfactor = i;
                int Secondfactor = num / i;
                sum = sum + Firstfactor + Secondfactor;
            }
        }
        if (sum == num) {
            return true;
        } else {
            return false;
        }
    }

    static void main() {
        System.out.println(checkPerfectNo(6));

    }
}
