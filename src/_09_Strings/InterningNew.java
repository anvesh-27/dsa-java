package _09_Strings;

public class InterningNew {
    static void main() {
//        String s1 = "raghav";
//        String s2 = ("raghav");
//        System.out.println(s1 == s2);  //true
        String s1 = "raghav";
        String s2 = new String("raghav");
        System.out.println(s1 == s2);   //false
        System.out.println(s1.equals(s2));
    }
}
