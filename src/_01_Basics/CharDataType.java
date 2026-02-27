package _01_Basics;

public class CharDataType {
    public static void main(String[] args) {
        //Typecasting - ek datatype se doosre datatype me conversion
        char ch = 'A';
        int x = ch; //Implicit typecasting
        System.out.println(x);
        char ch2 = 'a';
        int x2 = (int)ch2; //explicit typecasting
        System.out.println(x2);

        char ch3 = 'b';
        System.out.println(ch3+0);

        //Integer to charachter
        int x3 = 69;
        char ch4 = (char) x3;
        System.out.println(ch4);

    }
}
