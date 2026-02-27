package _05_Methods;

public class ReturnType {
    public static int Func1(){
        System.out.println("Yaayyyyy");
        return 5;  //khatam
    }

    public static void main(String[] args) {
        System.out.println(3+Func1());
        Func1(); //Stand alone call lagayi bas, won't print 5
    }
}
