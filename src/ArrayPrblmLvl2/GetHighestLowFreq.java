package ArrayPrblmLvl2;

import java.util.HashMap;

//TOUGH..thoda doubt rehta h aise q m jisme HashMap use hota h

public class GetHighestLowFreq {
    static int[] getHighestLowestFreq(int[] arr){
        HashMap<Integer,Integer> freq=new HashMap<>();

        //insert data here
        for(int num:arr){
            freq.put(num,freq.getOrDefault(num,0)+1);
        }
        for(int i:freq.keySet()){
            System.out.println(i+"->"+ freq.get(i));
        }
        //Hashmap is ready
        int HighestFreq=Integer.MIN_VALUE;
        int HighestNum=0;
        for(int key:freq.keySet()){
            int currentKey=key;
            int currentFreq=freq.get(key);
            if(currentFreq>HighestFreq){

                //Highest ko update krdo
                HighestFreq=currentFreq;
                HighestNum=currentKey;
            }
        }
        //for lowest Freq
        int lowestFreq=Integer.MAX_VALUE;
        int lowestNum=0;
        for(int key:freq.keySet()){
            int currentKey=key;
            int currentFreq=freq.get(key);
            if(currentFreq<lowestFreq){

                // time to update
                lowestFreq=currentFreq;
                lowestNum=currentFreq;
            }
        }

        int[] ans={HighestNum,lowestNum};
        return ans;

    }

    static void main() {
        int[] arr={1,2,2,3,3,3,4,4,5,5,6,6};
        int ans[]=getHighestLowestFreq(arr);
        System.out.println("Highest Freq wala Num:"+ans[0]);
        System.out.println("Lowest Freq wala Num:"+ans[1]);
    }


}
