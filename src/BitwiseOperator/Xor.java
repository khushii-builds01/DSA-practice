package BitwiseOperator;

public class Xor {
    static void main() {
        int [] arr={1,2,4,5};
        int n=5;
        int XOR=0;
        //xor from 1to n
        for(int i=1;i<=n;i++){
            XOR=XOR^i;

        }
        //xor from arr
        for(int i=0;i<arr.length;i++){
            XOR=XOR^arr[i];
        }
        System.out.println("Missing: " + XOR);

    }
}
