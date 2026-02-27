package _03_Loops;

import java.util.Scanner;

public class SumOfDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        int x;
        while (n != 0) {
            x = n%10;
            n = n/10;
            sum += x;
        }
        System.out.println("The sum is " + sum);
    }
}
