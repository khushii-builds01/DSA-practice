package ArrayProblemLvl1;

public class GetMaximum {
    static int getMaximum(int[] arr){
        int maxi=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>maxi){
                maxi=arr[i];
            }
        }
        //traverse whole array
        return maxi;
    }

    static void main() {
        int []arr={1,2,3,4,5,6,7};
        System.out.println(getMaximum(arr));
    }
}
