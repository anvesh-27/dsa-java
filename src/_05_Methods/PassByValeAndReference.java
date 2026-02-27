package _05_Methods;

public class PassByValeAndReference {
    public static void change(int x){
        x = 10;
    }
    public static void main(String[] args) {
        int x = 6;
        System.out.println(x);
        change(x);  //yahaan pe function me x dabba nhi bas uski value jaayegi
        System.out.println(x);
    }
}
