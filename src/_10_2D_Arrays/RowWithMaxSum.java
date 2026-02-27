package _10_2D_Arrays;

public class RowWithMaxSum {
    static void main() {
        int[][] arr = {{4,3,5,3},{4,6,1,7},{3,5,7,3}};
        int max_sum = Integer.MIN_VALUE;
        int ans = 0;
        for(int i=0;i<arr.length;i++){
            int row_sum = 0;
            for(int j=0;j<arr[0].length;j++){
                row_sum+=arr[i][j];
            }
            if(row_sum>max_sum){
                max_sum = row_sum;
                ans = i;
            }
        }
        System.out.println(max_sum+" "+ans);
    }
}
