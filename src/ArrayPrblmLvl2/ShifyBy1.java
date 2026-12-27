package ArrayPrblmLvl2;

public class ShifyBy1 {
    static void ShiftBy1(int[] arr){
        //step 1: store last element value
        int n=arr.length;
        int temp=arr[n-1];
        //step 2: shift all values by 1
        for(int i=n-1;i>0;i--){
            arr[i]=arr[i-1];
        }
        //step 3: last value ko index o pe store
        arr[0]=temp;
    }

    static void main() {
        int[] arr={1,2,3,4,5};
        ShiftBy1(arr);
        for(int x:arr){
            System.out.print(x+" ");
        }

    }

}
