package ArrayPrblmLvl3;

public class GetuniqueElement {
    static int getUniqueElement(int[] arr){
        int XorSum=0;
        for(int i=0;i<arr.length;i++){
            XorSum=XorSum^arr[i];
        }
        return XorSum;
    }
    public static void main(String[] args) {
        int[] arr={1,2,2,1,3,6,6};
        System.out.println("Unique Element is: "+ getUniqueElement(arr));
    }

}
