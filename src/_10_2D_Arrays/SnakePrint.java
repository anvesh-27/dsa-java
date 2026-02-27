package _10_2D_Arrays;

public class SnakePrint {
    static void main() {
        int[][] arr = {{4,3,5,3},{4,6,1,7},{3,5,7,3}};
        for(int i = 0;i<arr.length;i++){
            if(i%2==0){
                for(int j=0;j<arr[i].length;j++){
                    System.out.print(arr[i][j]);
                }
            }
            else{
                for(int j=arr[i].length-1;j>=0;j--){
                    System.out.print(arr[i][j]);
                }
            }
            System.out.println();
        }
    }
}
