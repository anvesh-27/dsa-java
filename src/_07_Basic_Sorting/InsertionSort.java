package _07_Basic_Sorting;

import static _07_Basic_Sorting.SelectionSort.print;

public class InsertionSort {
    static void main() {
        int[] arr = {4,1,7,3,9,1,0,8};
        int n = arr.length;
        int temp;
        print(arr);
        for(int i = 1; i < n; i++){
            int j = i;
            while(j > 0 && arr[j] < arr[j-1]){
                temp = arr[j-1];
                arr[j-1] = arr[j];
                arr[j] = temp;
                j--;
            }
        }
        print(arr);
    }
}
