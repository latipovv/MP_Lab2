package ControlFlow;

public class Forloop {
    public static void main(String[] args) {
        int n1 = 0, n2 = 1, nextTerm;
        System.out.println("First 10 Fibonacci numbers: ");
        System.out.println(n1);
        System.out.println(n2);

        for (int i = 3; i <= 10; i++) {
            nextTerm = n1 + n2;
            System.out.println(nextTerm);
            n1 = n2;
            n2 = nextTerm;
        }
    }
}
