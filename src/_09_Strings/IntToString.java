package _09_Strings;

import java.util.Scanner;

public class IntToString {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        String s  =  Integer.toString(a);
        System.out.println(s);
    }
}
