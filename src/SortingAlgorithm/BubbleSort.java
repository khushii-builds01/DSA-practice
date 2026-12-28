package SortingAlgorithm;

public class BubbleSort {
    static void bubbleSort(int[] arr) {
        int n=arr.length;
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-i-1;j++){
                if(arr[j]>arr[j+1]){
                    //swap
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
    }

    static void main() {
        int[] arr={5,6,3,1};
        bubbleSort(arr);
        System.out.println("Printing sorted array:");
        for(int value:arr){
            System.out.print(value + " "   );

        }
    }

}
