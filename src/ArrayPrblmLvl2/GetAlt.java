package ArrayPrblmLvl2;

// lec-28 k q chlre is folder m

public class GetAlt {
    static void getAlternate(int[] arr){
        int n=arr.length;
        int i=0;
        int j=n-1;
        while(i<=j){
            if(i==j){
                System.out.print(arr[i]);
            }
            else{
                //when i<j
                System.out.println(arr[i]);
                i++;
                System.out.println(arr[j]);
                j--;
            }
        }

    }

    static void main() {
        int[] arr={1,2,3,4,5,6};
        getAlternate(arr);
    }

}
