package ArrayPrblmLvl4;

import java.util.HashMap;

public class FindFirstRepeatingElement {
    static int FindFirstRepeatingElement(int[] arr){
        HashMap<Integer,Integer> freq = new HashMap<>();
        for(int num:arr){
            freq.put(num,freq.getOrDefault(num,0)+1);
        }
        for(int i:arr){
            if(freq.get(i)>1){
                return i;
            }
        }
        //agr koi fre>1 ni h
        return -1;
    }

}
