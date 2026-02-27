package _11_Recursion;

import java.util.Scanner;

public class PowerLinear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter base");
        int a = sc.nextInt();
        System.out.println("Enter exponent");
        int b = sc.nextInt();
        System.out.println(pow(a,b));
    }
    public static int pow(int a,int b){
        if(b==0) return 1;
        if(b==1) return a;
        if(b%2 == 0){
            return pow(a*a,b/2);
        }
        else return a*pow(a,b-1);
    }
}
