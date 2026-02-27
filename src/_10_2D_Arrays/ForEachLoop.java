package _10_2D_Arrays;

public class ForEachLoop {
    public static void main(String[] args) {
        int[][] arr = {{4,3,5,3},{4,6,1,7},{3,5,7,3}};
        for(int[] a : arr){
            for(int ele2 : a){
                System.out.print(ele2+" ");
            }
        System.out.println();}
    }
}
