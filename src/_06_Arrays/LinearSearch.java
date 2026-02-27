package _06_Arrays;

import java.util.Scanner;

public class LinearSearch {
    public static void main(String[] args) {
        int[] arr1 = {3,4,343,43,5,21};
        Scanner sc = new Scanner(System.in);
        int key = sc.nextInt();
        boolean flag = false;
        for (int i = 0; i < arr1.length; i++){
            if (arr1[i] == key){
                flag = true;
                break;
            }
            }
        if (flag) System.out.println("Mil gaya");
        else System.out.println("Nhi mila");
        }
    }

