package ArrayProblemLvl1;

public class GetUnsortedElement {
    static int getUnsortedElement(int[] arr){
        for(int i=0;i<arr.length;i++){
            if(arr[i+1]<=arr[i]){
                return arr[i+1];

            }

        }
        // although iski need ni h kyuki ek unsorted element ayega hi
        // but kuch n kuch return krna pdega warna error ayega so,
        return-1;
    }

    static void main() {
        int[] arr={1,2,3,4,6,5,8};
        System.out.println(getUnsortedElement(arr));
    }

}
