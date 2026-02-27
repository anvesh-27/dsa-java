package _04_Pattern_Printing;

import java.util.Scanner;

public class AlphabetSquare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1, a = 65; j <= n; j++) {
                System.out.print((char)a+ " ");
                a += 1;
            }
            System.out.println();
        }
    }
}
