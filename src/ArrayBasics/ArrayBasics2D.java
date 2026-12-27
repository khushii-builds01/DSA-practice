package ArrayBasics;

public class ArrayBasics2D {
    public static void main(String[] args) {
        // declaration
        int[][] arr;

        //allocation
        arr= new int[3][4];

        //iniatialisation
        int[][] brr= {
                {1,2},
                {3,4},
                {5,6},
                {9,0}
        };
        //System.out.println("brr[0][0]:"+brr[0][0]);
        int rowLength=brr.length;
        int colLength=brr[0].length;

        for(int row=0 ;row <=rowLength-1; row++) {
            for (int col = 0; col <= colLength - 1; col++) {
                System.out.print(brr[row][col] + " ");
            }
            System.out.println();
        }

    }
}
