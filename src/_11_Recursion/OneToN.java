package _11_Recursion;

public class OneToN {
    static void main() {
        int n = 5;
        print(n);
    }
//    public static void print(int a, int n){
//        if(a>n) return;
//        System.out.println(a);
//        print(a+1,n );
//    }
    public static void print(int n){
        if(n==0) return;
        System.out.println(n);
        print(n-1);
        if (n!=1) System.out.println(n);
    }
}
