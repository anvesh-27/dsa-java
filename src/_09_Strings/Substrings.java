package _09_Strings;

public class Substrings {
    static void main() {
        String s = "gopi";
        for (int i = 0; i < s.length(); i++) {
            for (int j = i; j < s.length(); j++) {
                System.out.print(s.substring(i, j+1)+" ");
            }
            System.out.println();
        }
    }
}
