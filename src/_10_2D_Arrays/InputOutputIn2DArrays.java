package _10_2D_Arrays;

import java.util.Scanner;

public class InputOutputIn2DArrays {
    static void main() {
        int[][] arr = new int[3][4];
        Scanner sc = new Scanner(System.in);
//        int[][] arr = {{4,3,5,3},{4,6,1,7},{3,5,7,3}};
        System.out.println(arr.length+" "+arr[0].length);
        for(int i=0;i<3;i++){
            for(int j=0;j<4;j++){
                arr[i][j] = sc.nextInt();
            }
        }
        for(int i=0;i<3;i++){
            for(int j=0;j<4;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
