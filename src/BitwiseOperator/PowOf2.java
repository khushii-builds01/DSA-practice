package BitwiseOperator;

public class PowOf2 {
    public static void main(String[] args) {
        int n=5;
        int count=0;
        while(n!=0){
            if((n&1)!=0){
                // ek set bit mil gyi
                count++;
            }
            // Right shift to remove this bit
            n=n>>1;
        }
        //Bit count
        System.out.println("Set Bit:"+ count);

    }
}

         //Adv
//        int n=8;
//        if((n&(n-1))==0){
//            System.out.println("Holds Power of 2");
//        }
//        else{
//            System.out.println("not Holds Power of 2");
//        }
