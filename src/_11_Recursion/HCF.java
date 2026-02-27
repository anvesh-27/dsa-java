package _11_Recursion;

public class HCF {
    static void main() {
        int n1 = 12;
        int n2 = 16;
        int ans = 1;
        if(n1>n2){
            int temp = n1;
            n1 = n2;
            n2 = temp;
        }
        for(int i = 1; i <= n1; i++){
            if(n1 % i == 0 && n2 % i == 0){
                ans = i;
            }
        }
        System.out.println(ans);
    }
}
