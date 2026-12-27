package ArrayPrblm2DLvl6;

import java.util.ArrayList;
import java.util.List;

public class SpriralMatrix {
    static List<Integer> PrintSpiraltMatrix(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        int m = matrix.length;
        int n = matrix[0].length;
        int StartRow = 0;
        int EndRow = m - 1;
        int StartCol = 0;
        int EndCol = n - 1;
        while (StartRow <= EndRow && StartCol <= EndCol) {
            //Starting row print krni h, L-R(from starting col to ending col)
            for (int col = StartCol; col <= EndCol; col++) {
                result.add(matrix[StartRow][col]);
            }
            StartRow++;
            //Ending col print krna h,T-B(from starting row to ending row)
            for (int row = StartRow; row <= EndRow; row++) {
                result.add(matrix[row][EndCol]);
            }
            EndCol--;
            //Ending row print krna h,R-L(from Ending col to starting col)
            // to cheack whether a valid endrow is present or not->startRow<=EndRow
            if(EndRow>=StartRow){
            for (int col = EndCol; col >= StartCol; col--) {
                result.add(matrix[EndRow][col]);
            }
            }
            EndRow--;
            //Starting col print krna h,B-T(from ending row  to starting row )
            //check krenge valid starting col present h ya ni
            if(StartCol<=EndCol) {
                for (int row = EndRow; row >= StartRow; row--) {
                    result.add(matrix[row][StartCol]);
                }
            }
            StartCol++;
        }


        return result;



    }

    static void main() {
        int[][] arr = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        List<Integer> ans = SpriralMatrix.PrintSpiraltMatrix(arr);
        System.out.println(ans);
    }


}


