package _06_Arrays;

import java.util.Arrays;

public class ShallowCopyDeepCopy {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5}; //20 byte saath me
        int[] x = arr;  //x is a shallow copy of arr
//        x[0] = 100;
        int[] y = Arrays.copyOf(arr, arr.length);  //deep copy
        y[0] = 100;
        System.out.println(arr[0]);


    }
}
