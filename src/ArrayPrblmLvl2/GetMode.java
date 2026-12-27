package ArrayPrblmLvl2;

import java.util.HashMap;

// TOUGH
public class GetMode {
    static int getMode(int[] arr){
        HashMap<Integer,Integer> freq=new HashMap<>();

        for(int num:arr){
            freq.put(num,freq.getOrDefault(num,0)+1);
        }
        for(int i:freq.keySet()){
            System.out.print(i+"->"+freq.get(i)+" ");
        }
        int maxFreq=-1;
        int maxFreqwaliKey=-1;
        for(int key:freq.keySet()){
            int currentkey=key;
            int currentkeyFreq=freq.get(key);
            if(currentkeyFreq>maxFreq){

                // naya max mil gya
                maxFreq=currentkeyFreq;
                maxFreqwaliKey=currentkey;
            }

        }
        //loop se bahr aane pe maxFreq wali key ready hogi
        return maxFreqwaliKey;

    }
    public static void main(String[] args) {
        int[] arr={1,2,2,3,3,3,3,4,5,6,6};

        int ans=getMode(arr);
        System.out.println();
        System.out.println("Max Freq wali key is:"+ ans);
    }

}
