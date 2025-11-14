
public class program4 {
    public static void main(String[] args) {
        int num = Integer.parseInt(args[0]);

        // Forward table
        System.out.println("Table of " + num + ":");
        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " x " + i + " = " + (num * i));
        }

        // Reverse table
        System.out.println("\nReverse Table of " + num + ":");
        for (int i = 10; i >= 1; i--) {
            System.out.println(num + " x " + i + " = " + (num * i));
        }
    }
}
