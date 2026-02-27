package _11_Recursion;

public class TowerOfHanoi {
    static void main() {
        int n = 3;
        toh(n, 'A', 'B', 'C');
    }
    public static void toh(int n, char from, char via, char to) {
        if (n == 0) return;
        toh(n - 1, from, to, via);
        System.out.println(from + "->" + to);
        toh(n - 1, via, from, to);
    }
}
