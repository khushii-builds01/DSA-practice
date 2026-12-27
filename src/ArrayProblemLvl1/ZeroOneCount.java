package ArrayProblemLvl1;

public class ZeroOneCount {
    static int[] ZeroOneCount(int[] arr){
        int ZeroCount=0;
        int OneCount=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==0){
                ZeroCount++;
            }
            else if(arr[i]==1){
                OneCount++;
            }
        }
        int[] ans= {ZeroCount,OneCount};
        return ans;
    }
    public static void main(String[] args) {
        int[] arr={1,1,0,0,1,8,0,1};
        int[] ans=ZeroOneCount(arr);
        System.out.println("Zero counts:"+ans[0]);
        System.out.println("One counts:"+ans[1]);
    }
}

//hr q me sir ne bs jo function k andr initialize kiya use count kiya space
//  k liye baki fn calling time jo arr apn ne initialize kiye uska space ni count kiya
