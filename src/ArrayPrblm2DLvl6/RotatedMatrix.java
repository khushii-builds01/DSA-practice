package ArrayPrblm2DLvl6;

import java.util.Arrays;

public class RotatedMatrix {
    static int[][] PrintRotatedMatrix(int[][] matrix,int N) {
        //Step:1 transpose
        //Step:2 swap martrix[i][j], atrix[j][i]
        for(int i=0;i<N;i++){
            for(int j=i+1;j<N;j++){
                //Swap matrix[i][j], matrix[j][i]
                int temp=matrix[i][j];
                matrix[i][j]=matrix[j][i];
                matrix[j][i]=temp;
            }
        }
        //Step:3 reverse all rows
        for(int row=0;row<N;row++) {
            int StartCol = 0;
            int EndCol = N - 1;
            //Swap matrix[row][StartCol],matrix[row][EndCol]
            while (StartCol < EndCol) {
                int temp = matrix[row][StartCol];
                matrix[row][StartCol] = matrix[row][EndCol];
                matrix[row][EndCol] = temp;
                StartCol++;
                EndCol--;
            }
        }
        return matrix;
    }

    static void main() {
        int arr[][]={{1,2,3},{4,5,6},{7,8,9}};
        int[][] result=PrintRotatedMatrix(arr,3);
       // System.out.println(Arrays.deepToString(result));  ya yeh likho ya for enhanced loop
        for(int[] Ans : result){
            System.out.println(Arrays.toString(Ans));
        }

    }
}
