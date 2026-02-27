package _07_Basic_Sorting;

public class SelectionSort {
    public static void print(int[] arr) {
        BubbleSort.print(arr);
    }

    static void main() {
        int[] arr = {5, -2, 6, 7, 2, 0, 7, 2};
        int n = arr.length;
        print(arr);

        int temp;
        for(int i = 0; i < n; i++){
            int min = Integer.MAX_VALUE;
            int mindx = -1;
            for(int j = i; j < n; j++){
                if(arr[j] < min){
                    min = arr[j];
                    mindx = j;
                }
            }
            //Swap
            temp = arr[i];
            arr[i] = arr[mindx];
            arr[mindx] = temp;
        }
        print(arr);
    }
}