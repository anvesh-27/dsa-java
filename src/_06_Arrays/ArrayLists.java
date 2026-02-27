package _06_Arrays;

import java.util.ArrayList;

public class ArrayLists {
    static void main() {
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(25);
        arr.add(18);
        arr.add(54);
        arr.add(8);
        arr.add(1);

        System.out.println(arr.get(2));
        arr.set(3,50); // arr[3] = 50
        System.out.println(arr);

        int  n = arr.size(); //arr.length
        //25, 18, 54, 50, 1
        arr.add(78);
        arr.add(3,69);
        System.out.println(arr);
        arr.remove(arr.size()-1);
        System.out.println(arr);

        
    }
}
