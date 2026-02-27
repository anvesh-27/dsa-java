package _01_Basics;

import java.util.Scanner;

public class AreaOfCircle {
    public static void main(String[] args) {
        // isko comment kehte hain
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the radius of the circle: ");
        double radius = sc.nextDouble();
        double area = 3.141592 * radius * radius;
        System.out.println(area);

    }
}
