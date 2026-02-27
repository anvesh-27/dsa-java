package _02_If_Else;

import java.util.Scanner;

public class TernaryBasic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        System.out.println((n%2==0)?"Even":"Odd");
    }
}
