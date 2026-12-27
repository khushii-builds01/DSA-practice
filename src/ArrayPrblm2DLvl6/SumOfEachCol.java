package ArrayPrblm2DLvl6;

import java.util.ArrayList;
import java.util.List;

public class SumOfEachCol {
    static List<Integer> SumOfCol(int[][] arr){
        List<Integer> result=new ArrayList<>();

        int m=arr.length;
        int n=arr[0].length;
        //Traversal
        for(int col=0;col<n;col++){
            //new col m enter krte time sum=0 kr denge
            int sum=0;
            for(int row=0;row<m;row++){
                sum+=arr[row][col];
            }
            //rows ki sbhi values m travel and add krne k baad sum variable m
            //hamrae col sum ki value ready rhegi
            result.add(sum);
        }
        return result;

    }

    static void main() {
        int[][] arr=new int[][]{{1,2,3},{4,5,6},{7,8,9}};
        List<Integer> result=SumOfCol(arr);
        System.out.println(result);
    }
}
