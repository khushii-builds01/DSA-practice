package ArrayBasics;

public class maxIn2DArray {
    public static void main(String[] args) {
        int arr[][]= {
                {1, 20},
                {31, 4},
                {55, 16}
        };
        int max=arr[0][0];
        for(int i=0; i<=arr.length-1; i++){
            for(int j=0; j<=arr[i].length-1; j++){
                if(max<arr[i][j]){
                    max=arr[i][j];
                }

            }
        }
        System.out.println("max:"+max);

    }
}
