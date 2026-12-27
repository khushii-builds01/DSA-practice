package ArrayBasics;

public class TraversePrint2DArray {
    public static void main(String[] args) {
        int[][] brr= {
                {1,2},
                {3,4,5,6},
                {5,6,8},
                {9,0,1}
        };
        int rowlength=brr.length;
        for(int row=0;row<=rowlength-1;row++) {
            //current row ka col
            int collength=brr[row].length;
            for(int col=0;col<=collength-1;col++) {
                System.out.print(brr[row][col]+" ");
            }
            System.out.println();
        }

    }
}
