package _09_Strings;

public class StringBuilders {
    public static void main(String[] args) {
        StringBuilder s =  new StringBuilder("Raghav");
        System.out.println(s.length()+" "+s.capacity());
        s.append("garg");
        System.out.println(s);
        System.out.println(s.length()+" "+s.capacity());
    }
}
