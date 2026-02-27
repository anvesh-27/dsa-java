package _02_If_Else;
import java.util.Scanner;

public class AbsoluteValue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num = sc.nextInt();
        if (num >= 0 ){
            System.out.println("The absolute value is " + num);
        }
        else{
            System.out.println("The absolute value is " + -num);
        }
        if (num < 0 ){
            num = -num;
        }
        System.out.println(num);


    }
}
