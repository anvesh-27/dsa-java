package _06_Arrays;

public class Merge_2_Sorted_Arrays {
    static void main() {
        int[] a = {2, 5, 6, 9};
        int[] b = {1, 3, 4, 5, 7, 8};

        int[] c = new int[a.length+b.length];

        for(int ele : c){
            System.out.print(ele+" ");
        }
        System.out.println();
        merge(a, b, c);
        for(int ele : c){
            System.out.print(ele+" ");
        }
    }
    public static void merge(int[]a , int[] b, int[] c){
        int i = 0, j = 0, k = 0;
        while(i < a.length && j < b.length){
            if(a[i] < b[j]){
                c[k++] = a[i++];
            }
            else{
                c[k++] = b[j++];
            }
        }
        if(i == a.length){
            while(j < b.length){
                c[k++] = b[j++];
            }
        }
        else{
            while (i < a.length){
                c[k++] = a[i++];
            }
        }
    }
}
