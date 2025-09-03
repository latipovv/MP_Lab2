package Variables;

public class Swap {
    public static void main(){
        int a = 10;
        int b = 20;

        System.out.println("Before swap: a=" + a + ", b=" + b);

        a=a+b;
        b=a-b;
        a=a-b;

        System.out.println("After swap: a=" + a + ", b=" + b);
    }
}
