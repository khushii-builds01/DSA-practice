package ArrayPrblm2DLvl6;

import java.sql.SQLOutput;
import java.util.Arrays;

public class TransposeOfMatrix {
    static int[][] printTranspose(int[][] matrix){
        if(matrix==null||matrix.length==0){
            return null;
        }
        //for original array
        int TotalRows=matrix.length;
        int TotalCols=matrix[0].length;

        //for new array
        int NewTotalRows=TotalCols;
        int NewTotalCols=TotalRows;
        int[][] ans=new int[NewTotalRows][NewTotalCols];

        //actual logic
        for(int i=0;i<TotalRows;i++){
            for(int j=0;j<TotalCols;j++){
                ans[j][i]=matrix[i][j];
            }

        }
        return ans;

    }

    static void main() {
        int[][] arr={{1,2,3},{4,5,6},{7,8,9}};
        int[][] result=printTranspose(arr);
//        for(int i=0;i<result.length;i++ ){
//            for(int j=0;j<result[i].length;j++){
//                System.out.print(result[i][j]+" ");
//            }
//            System.out.println();
//        }
        // use this enhanced for loop instead of normal for loo
        //bs Arrays.toString krna pdega jisse arrays readable format m aajaye
        for(int[] Ans : printTranspose(arr)) {
            System.out.println(Arrays.toString(Ans));
        }


    }
}
