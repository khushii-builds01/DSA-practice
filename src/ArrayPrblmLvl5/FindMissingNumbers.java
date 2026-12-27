package ArrayPrblmLvl5;

import java.util.ArrayList;
import java.util.List;

public class FindMissingNumbers {
    static List<Integer> findMissingNumbers(int[] arr) {
        List<Integer> ans = new ArrayList<>();
        int n = arr.length;
        //marking
        for(int index = 0; index <n; index++) {
            int value=Math.abs(arr[index]);
            int position=value - 1;   // how position uses index
            //mark the position
            if(arr[position]>0){
                arr[position]=-arr[position];
            }

        }
        // traverse array whenever you encounter positive value print the number
        for(int i=0; i<n; i++){
            if(arr[i]>0){
                ans.add(i+1);
            }
        }
        return ans;

    }

    static void main() {
        int[] arr = {1,2,3,4,5,3};
        List<Integer> result=findMissingNumbers(arr);
        System.out.println(result);

    }

}

