package ArrayBasics;

public class MultiplyOfElementsIn2DArray {
    public static void main(String[] args) {
        int arr[][]= {
                {1, 2},
                {3, 4},
                {5, 6}
        };
        int mul=1;
        for(int i=0;i<arr.length;i++) {
            for(int j=0;j<arr[i].length;j++) {
                mul = mul*arr[i][j];
            }
        }
        System.out.println(mul);

    }
}
