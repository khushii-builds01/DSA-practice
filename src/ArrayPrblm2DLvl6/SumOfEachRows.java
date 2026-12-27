package ArrayPrblm2DLvl6;

import java.util.ArrayList;
import java.util.List;

public class SumOfEachRows {
    static  List<Integer> SumOfRows(int[][] arr){
        List<Integer> result=new ArrayList<>();
        int m=arr.length;
        int n=arr[0].length;
        //traversal
        for(int row=0;row<m;row++){
            // new row m enter krte hi sum=0 kr denge
            int sum=0;

            for(int col=0;col<n;col++){
                sum=sum+arr[row][col];
            }
            //sbhi col ki value ko travel nd add krne k baad tb sum wale variable m
            //entire row ka sum ready hoga
            result.add(sum);
        }
        return result;
    }

    static void main() {
        int[][] arr = {{1 ,2, 3}, {4,5,6},{7,8,9}};
        List<Integer> ans=SumOfRows(arr);
        System.out.println(ans);


        }


}
