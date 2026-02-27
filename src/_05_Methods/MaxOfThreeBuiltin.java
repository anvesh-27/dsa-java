package _05_Methods;

import java.util.Scanner;

public class MaxOfThreeBuiltin {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int a = input.nextInt();
        int b = input.nextInt();
        int c = input.nextInt();
        System.out.println(Math.max(Math.max(a,b), c));
    }
}
