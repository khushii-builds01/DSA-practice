package ArrayPrblmLvl3;


//lec-29 LEVEL-3
//Q-1...arrange 0 and 1 in

public class Arrange0And1 {
    static int[] Arrange0And1(int[] arr){
        int n=arr.length;
        int i=0;
        int j=n-1;
        while(i<j){
            //1->if arr[i]=1 && arr[j]=0 swap them
            if(arr[i]==1&&arr[j]==0){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
            }
            //2->if arr[i]=1 i++ krdo
            if(arr[i]==0){
                i++;
            }
            //3-> if arr[j]=0 j-- krdo
            if(arr[j]==1){
                j--;
            }
        }
        return arr;
    }
    static void main() {
        int[] arr={1,0,1,1,0,0,1};
        int[] ans=Arrange0And1(arr);
        for(int num:ans){
            System.out.print(num+" ");
        }
    }

}
