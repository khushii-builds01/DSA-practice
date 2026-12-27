package ArrayProblemLvl1;

public class GetPosNegSum {
    static int[] getPosNegSum(int[] arr) {
        int Positive = 0;
        int Negative = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) {
                Positive = Positive + arr[i];
            } else {
                Negative = Negative + arr[i];
            }

        }
        int[] ans= {Positive, Negative};
        return ans;
    }
    public static void main(String[] args) {
        int[] arr={1,2,-3,-4,-5,6};
        int[] ans=getPosNegSum(arr);

        System.out.println("Sum of Positive no:"+ ans[0]);
        System.out.println("Sum of Negative no:"+ ans[1]);
    }

}
