package ArrayPrblmLvl4;

public class FindPivotIndex {
    static int findPivotIndex(int[] arr){
        int n=arr.length;
        int leftSum[]= new int[n];
        int RightSum[]= new int[n];

        //fill leftSum wala array
        leftSum[0]= arr[0];
        for(int i=1;i<n;i++){
            leftSum[i]= leftSum[i-1]+arr[i];
        }
        //fill RightSum wala array
        RightSum[n-1]= arr[n-1];
        for(int i=n-2;i>=0;i--){
            RightSum[i]= RightSum[i+1]+arr[i];
        }
        //check for equality
        for(int i=0;i<n;i++){
            if(leftSum[i]==RightSum[i]){
                return i;

            }
        }
        return -1;
    }

    static void main() {
        int [] arr={1,4,3,3,2,6};
        int result = findPivotIndex(arr);
        System.out.println(result);


    }

}
