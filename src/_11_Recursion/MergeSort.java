package _11_Recursion;

public class MergeSort {
    static void main() {
        int[] arr = {5,2,8,-5,1,6,7,3};
        mergesort(arr);
        for(int ele : arr){
            System.out.print(ele+" ");
        }
    }
    static void mergesort(int[] arr) {
        int n = arr.length;
        if(n==1) return;
        //Step 1 divide array in 2 parts
        int[] a =  new int[n/2], b =  new int[n - n/2];
        //Step 2 fill both arrays
        int idx = 0;
        for (int i = 0; i < a.length; i++) a[i] = arr[idx++];
        for(int j = 0 ; j < b.length; j++) b[j] = arr[idx++];
        //Step 3 Magic
        mergesort(a);
        mergesort(b);
        //Step 4 Merge a and b into arr
        merge(a,b,arr);
    }
    static void merge(int[] a, int[] b, int[] arr) {
        int i = 0, j = 0, k = 0;
        while (i < a.length && j < b.length) {
            if (a[i] <= b[j]) arr[k++] = a[i++];
            else arr[k++] = b[j++];
        }
        while (i < a.length) arr[k++] = a[i++];
        while (j < b.length) arr[k++] = b[j++];
    }
}
