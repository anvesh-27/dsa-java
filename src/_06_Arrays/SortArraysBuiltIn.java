package _06_Arrays;

import java.util.Arrays;

public class SortArraysBuiltIn {
    public static void main(String[] args) {
        int[] arr1 = {3,42,53,-32,432,1,43,56};
        printArray(arr1);
        Arrays.sort(arr1);
        printArray(arr1);

    }
    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}
