package SortingAlgorithm;

public class SelectionSort {
    static void selectionSort(int[] arr) {
        int n = arr.length;
        // for outer loop
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            //inner loop for comparison-> arr[i] and minIndex;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }


            //after checking all iterations..minIndex ko correct location m dalenge by swapping
            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }
    }


    static void main() {
        int arr[] = {6, 5, 1, 4, 3};
        selectionSort(arr);
        for (int result : arr) {
            System.out.println(result);
        }
    }
}

