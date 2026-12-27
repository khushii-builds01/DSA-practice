package ArrayPrblmLvl2;

// My approach
public class GetReverseArr {
    static int[] getReverseArray(int[] arr){
        int[] ans=new int[arr.length];
        int j=0;
        for(int i=arr.length-1;i>=0;i--){
            ans[j]=arr[i];
            j++;
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] arr={1,2,5,4,7,9};
        int[] khu=getReverseArray(arr);
        for(int i:khu){
            System.out.print(i+" ");
        }
    }
}

//Q-1 (sir ki approach)
//    static void ReverseArray(int[] arr){
//        int n=arr.length;
//        int i=0;
//        int j=n-1;
//        while(i<=j){
//            // swap
//            int temp=arr[i];
//            arr[i]=arr[j];
//            arr[j]=temp;
//            // i ko aage badhao
//            i++;
//            //j ko piche kro
//            j--;
//        }
//        // Your array has been reversed..print
//        for(int k:arr){
//            System.out.print(k+" ");
//        }
//
//    }
//
//    static void main() {
//        int[] arr={1,2,3,4,5,6};
//        ReverseArray(arr);
//    }

