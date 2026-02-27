package _09_Strings;

public class PassingStringToMethod {
    static void main() {
        String s = "Hello World";
        System.out.println(s);
        change(s);
        System.out.println(s);
    }
    static void change(String x){
        x = "llll";
    }
}
