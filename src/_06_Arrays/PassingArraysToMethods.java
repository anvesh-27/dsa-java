package _06_Arrays;

public class PassingArraysToMethods {
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4, 5};  // this array is created and arr1 is accessing it through its address
        System.out.println(arr1[2]);
        change(arr1);
        System.out.println(arr1[2]);
    }
    public static void change(int[] brr) {   //Whenever we pass array to methods the array is passed by reference
        brr[2] = 43;
    }
}
