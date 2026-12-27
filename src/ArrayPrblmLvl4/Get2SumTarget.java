package ArrayPrblmLvl4;

public class Get2SumTarget {
    static int[] get2SumTarget(int[] arr, int target){
        int n=arr.length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i]+arr[j]==target){
                    int[] ans={i,j};
                    return ans;

                }
            }
        }
        return null;
    }

    static void main() {
        int[] arr={1,2,3,5,4,6};
        for(int num:get2SumTarget(arr,10)){
            System.out.println("indices are:"+ num);
        }
    }


}
