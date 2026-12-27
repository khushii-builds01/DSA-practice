package ArrayProblemLvl1;

public class FindTarget {
    static boolean findTarget(int []arr,int target){
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                return true;
            }
        }
        //pura array traverse kr liya didn't find target means target not present
        return false;
    }

    static void main() {
        int [] arr = {1,2,3,4,5,9};
        boolean ans=findTarget(arr,10);
        System.out.println(ans);

    }
}
