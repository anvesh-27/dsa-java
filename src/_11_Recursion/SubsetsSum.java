package _11_Recursion;

import java.util.ArrayList;

public class SubsetsSum {
    public static void subsets(ArrayList<ArrayList<Integer>> subs, ArrayList<Integer> ans, int[] arr, int idx){
        if(idx == arr.length){
            subs.add(ans);
            return;
        }
        int num = arr[idx];
        subsets(subs, ans, arr, idx+1); //skip
        ans.add(num);
        subsets(subs, ans, arr, idx+1);  //pick
    }

    static void main() {
        int[] arr = {2,3};
        ArrayList<ArrayList<Integer>> subs = new ArrayList<>();
        ArrayList<Integer> ans = new ArrayList<>();
        ArrayList<Integer> res = new ArrayList<>();
        subsets(subs, ans, arr, 0);
        System.out.println(subs);
    }
}
