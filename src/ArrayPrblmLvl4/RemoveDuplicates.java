package ArrayPrblmLvl4;

public class RemoveDuplicates {
    public static int RemoveDuplicates(int[] nums) {
        int n=nums.length;
        int i=0;
        int j=1;
        while(j<n){
            if(nums[i]==nums[j]){
                j++;
            }
            else{
                i++;
                nums[i]=nums[j];
                j++;
            }
        }
        return i+1;
    }

    static void main() {
        int[] arr = {1,1,2,3,4,4,5};
        int k=RemoveDuplicates(arr);
        for(int x=0;x<k;x++){
            System.out.print(arr[x]+" ");
        }
    }


}
