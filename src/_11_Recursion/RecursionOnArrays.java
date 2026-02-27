package _11_Recursion;

public class RecursionOnArrays {
    static void main() {
        int[] arr = {5,3,7,12,76,9,34,5};
//        recprint(arr, 0);
        int ele = 71;
        System.out.println(exists(arr,ele,0));
    }

    public static boolean exists(int[] arr, int ele, int index){
        if(index == arr.length) return false;
        if(arr[index] == ele) return true;
        return exists(arr, ele, index+1);
    }

    public static void recprint(int[] arr, int indx){
        if(indx == arr.length) return;
        System.out.print(arr[indx]);
        recprint(arr, indx+1);
    }
}
