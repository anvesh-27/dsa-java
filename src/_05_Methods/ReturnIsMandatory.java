package _05_Methods;

public class ReturnIsMandatory {
    public static void main(String[] args) {
        System.out.println(func1(3));
    }
    public static int func1(int a){
        if (a<5){
            return a;
        }
        else{
            return -1;
        }
    }
}
