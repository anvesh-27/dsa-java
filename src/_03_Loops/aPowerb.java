package _03_Loops;

import java.util.Scanner;

public class aPowerb {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = 1;
        for (int i = a; i > 0; i--) {
            c = c*b;
//            System.out.println(b);
        }
        System.out.println(c);
    }
}
