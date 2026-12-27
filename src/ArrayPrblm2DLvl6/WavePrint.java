package ArrayPrblm2DLvl6;

import java.util.ArrayList;
import java.util.List;

public class WavePrint {
    static List<Integer> WavePrint(int[][] arr){
        List<Integer> result=new ArrayList<>();
        int m=arr.length;
        int n=arr[0].length;
        //lets move col wise
        for(int col=0;col<n;col++){
            //hr ek col k index ko check kro even/odd hai
            if((col&1)==1){
                //odd
                //notto to top
                for(int row=m-1;row>=0;row--) {
                    result.add(arr[row][col]);
                }
                  }
                else{
                    //even
                //top to bottom
                    for(int row=0;row<m;row++){
                        result.add(arr[row][col]);
                    }
                }
            }
        return result;
        }

    static void main() {
        int[][] arr=new int[][]{{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};
        List<Integer> ans=WavePrint(arr);

        System.out.println(ans);


    }
    }



