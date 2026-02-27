package _08_Binary_Search;

public class BinarySearchBasic {
    static void main() {
        int[] arr = {-76, -4, 9, 28, 47, 49, 510, 615, 9911, 99999};
        int lo = 0;
        int hi = arr.length - 1;
        int mid = (lo + hi)/2, target = 49;
        boolean flag = false;
        while(lo <= hi){
            mid = (lo+hi)/2;
            if(arr[mid] > target){
                hi = mid - 1;
            }
            else if (arr[mid] < target) {
                lo = mid + 1;
            }
            else if (arr[mid] == target) {
                flag = true;
                break;
            }
        }
        if(flag) System.out.println("Element found at " + mid);
        else System.out.println("Element not found");
    }
}
