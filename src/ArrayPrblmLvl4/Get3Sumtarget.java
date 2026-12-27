package ArrayPrblmLvl4;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Get3Sumtarget {
    static List<List<Integer>> get3Sumtarget(int[] arr){
        Set<List<Integer>> output = new HashSet<>();
        int target=0;
        int n=arr.length;
        for(int i=0;i<n-2;i++){
            for(int j=i+1;j<n-1;j++){
                for(int k=j+1;k<n;k++){
                    if(arr[i]+arr[j]+arr[k]==target){
                        List<Integer> temp=new ArrayList<>();
                        temp.add(arr[i]);
                        temp.add(arr[j]);
                        temp.add(arr[k]);
                        output.add(temp);
                    }

                }
            }

        }
        // fn m list output ayega aisa define kiya h isliye set ko ArrayList m convert krna pda
        //if we want to print direct ouput...fn ko set k liye define krna pdega bs!
        return new ArrayList<>(output);
    }

    static void main() {
        int[] arr={1,0,-1,1,0,-1,1};
        for(List<Integer> triplet:get3Sumtarget(arr)){
            System.out.println(triplet);
        }

    }

}

//Two pointer+sorting method for O(n^2) time complexity
