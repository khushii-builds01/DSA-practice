package ArrayProblemLvl1;

public class GetAverage {

    static double getAverage(int[] arr) {
        int sum = 0;
        for (int i : arr) {
            sum = sum + i;
        }
        double avg = (double) sum / arr.length;
        return avg;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6};
        System.out.println(getAverage(arr));
    }
}
