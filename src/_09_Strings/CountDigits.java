package _09_Strings;

import java.util.Scanner;

public class CountDigits {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        String s = Integer.toString(x);
        int count = s.length();
        System.out.println(count);
    }
}
