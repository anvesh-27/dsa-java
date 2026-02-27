package _06_Arrays;

public class ReverseArray {
    static void main() {
        int [] arr = {3, 19, 56, 9, 83, 18, 24, 25, 85, 14};
        int n = arr.length;
        int temp, i = 0, j = n-1;
        while(i<j){
            temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        for (int ele : arr) System.out.print(ele+" ");
    }
}
