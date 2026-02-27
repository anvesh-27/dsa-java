package _10_2D_Arrays;

public class ColumnWisePrint {
    static void main() {
        int[][] arr = {{4,3,5,3},{4,6,1,7},{3,5,7,3}};
        for(int j=0;j<4;j++){
            for(int i=0;i<3;i++){
                System.out.print(arr[i][j]);
            }
            System.out.println();
        }
    }
}
