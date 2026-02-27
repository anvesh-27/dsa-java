package _07_Basic_Sorting;

public class BubbleSort {
    public static void print(int[] arr){
        for(int ele : arr){
            System.out.print(ele+" ");
        }
        System.out.println();
    }

    static void main() {
        int[] arr = {5, -2, 6, 7 ,2, 0, 7, 2};
        int n = arr.length;
        print(arr);
        int temp;
//        for(int i = 0; i < n-1; i++){
//            for(int j = 0; j < n-1-i; j++){
//                if(arr[j] > arr[j+1]){
//                    temp = arr[j];
//                    arr[j] = arr[j+1];
//                    arr[j+1] = temp;
//                }
//            }
//        }
        //bubble sort optimized
        for(int i = 0; i < n-1; i++) {
            boolean issorted = true;
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    issorted = false;
                }
            }
            if(issorted) break;
        }
        print(arr);
    }
}
