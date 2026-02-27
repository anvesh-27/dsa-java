package _05_Methods;

import java.util.Scanner;

public class PermutationAndCombination {
    public static int factorial(int n){
        int result = 1;
        for (int i = 1; i <= n; i++){
            result *= i;
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int r = sc.nextInt();

        int ncr = factorial(n)/(factorial(r)*factorial(n-r));
        System.out.println(ncr);
    }
}
