package ArrayPrblmLvl5;

public class KadanesAlgo {
    static int MaxSumOfSubArray(int[] arr) {
        int n = arr.length;
        int maxSum = Integer.MIN_VALUE;
        int sum = 0;
        for(int i=0;i<n;i++) {
            //Step:1 create sum
            sum= sum+arr[i];

            //update maxSum
            if(sum>maxSum) {
                maxSum = sum;
            }
            //check sum for negative value
            if(sum<0) {
                sum=0;
            }

        }
        //return maxSum
        return maxSum;
    }

    static void main() {
        int [] arr={5,4,-1,7,8};
        int result = MaxSumOfSubArray(arr);
        System.out.println(result);
    }
}


//if(sum > maxSum) {
//    maxSum = sum;
//}

//maxSum = Math.max(maxSum,sum);we can use this instead of above code this will directly give max value