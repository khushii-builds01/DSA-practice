package ArrayProblemLvl1;

public class MultiplyBy10 {
    static int[] MultiplyBy10(int[] arr) {
        int size=arr.length;
        int newArray[]= new int[size];
        for(int i=0;i<size;i++){
            int Element=arr[i];
            int newElement=Element*10;
            newArray[i]= newElement;
        }
        //updated array
        return newArray;
    }
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        int[] ans=MultiplyBy10(arr);
        System.out.print("printing new array:");
        for(int i:ans){
            System.out.print(i+" ");
        }

    }

}
