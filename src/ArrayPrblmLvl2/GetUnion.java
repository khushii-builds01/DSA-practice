package ArrayPrblmLvl2;

import java.util.HashSet;

//TOUGH
public class GetUnion {
    static int[] getUnion(int[] arr1, int[] arr2) {

        HashSet<Integer> set = new HashSet<>();

        for(int i = 0; i < arr1.length; i++) {
            set.add(arr1[i]);
        }

        for(int i = 0; i < arr2.length; i++) {
            set.add(arr2[i]);
        }

        int[] ans = new int[set.size()];
        int k = 0;

        for(int num : set) {
            ans[k] = num;
            k++;
        }

        return ans;
    }

    static void main() {
        int[] arr1 = {1,2,3,4,5,6,6};
        int[] arr2 = {1,2,3,4,5,6,6};
        int[] ans = getUnion(arr1, arr2);
        for(int num : ans) {
            System.out.print(num);
        }
    }


}
