package MainFunction;

public class Main {
    public static void main(String[] args) {
        // args.length is like argc in C++
        System.out.println("Number of arguments received: " + args.length);

        System.out.println("Arguments are:");
        for (int i = 0; i < args.length; i++) {
            System.out.println("Argument " + (i + 1) + ": " + args[i]);
        }
    }
}
