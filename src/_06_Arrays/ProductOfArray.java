package _06_Arrays;

public class ProductOfArray {
    public static void main(String[] args) {
        int[] arr = {3,4,4,43,5,21};
        int product = 1;
        for (int i = 0; i < arr.length; i++) {
            product *= arr[i];
        }
        System.out.println(product);
    }
}
