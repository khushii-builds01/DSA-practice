package SortingAlgorithm;

public class InsertionSort {
    static void insertionSort(int[] arr){
        int n=arr.length;
        for(int i=1;i<n;i++){
            int curr=i;
            int pre=i-1;
            int currVal=arr[i];
            //shifting
            while( pre>=0 && currVal<arr[pre]){
                arr[pre+1]=arr[pre];  // jise equal krte h woh rhs m rehta hm
                pre--;
            }
            //placement
            //hmne jb pre ko pre+1 pe shift kiya frr pre-- kiya toh pre+1 hi toh blank hogi jaha hum
            //value put krenge
            arr[pre+1]=currVal;

        }

    }

    static void main() {
        int[] arr={1,3,2,6,5,8,4};
        insertionSort(arr);
        for(int result:arr){
            System.out.print(result+" ");
        }
    }
}
