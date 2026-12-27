package ArrayPrblmLvl3;

public class GetMissing {
    static int getMissing(int[] arr){
        //xor with all array elements
        int XorSum=0;
        for(int n:arr){
            XorSum=XorSum^n;
        }
        //xor with all range
        for(int i=0;i<=arr.length;i++){
            XorSum=XorSum^i;
        }
        //ans aa jyega
        return XorSum;
    }

    static void main() {
        int[] arr={0,2,3,4,5};
        System.out.println("Missing Element is: "+ getMissing(arr));
    }

}
