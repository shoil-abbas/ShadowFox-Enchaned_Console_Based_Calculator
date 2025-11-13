package calculator;
import java.util.Scanner;

public class ScientificCalculator {
    Scanner sc = new Scanner(System.in);

    public void menu(){
         System.out.println("\n-- Scientific Calculations --");
        System.out.println("1. Square Root\n2. Power\n3. Sine\n4. Cosine");
        System.out.print("Enter your choice: ");
        int ch = sc.nextInt();

        switch (ch) {
            case 1 -> {
                System.out.print("Enter number: ");
                double x = sc.nextDouble();
                System.out.println("Result: " + Math.sqrt(x));
            }
            case 2 -> {
                System.out.print("Enter base: ");
                double base = sc.nextDouble();
                System.out.print("Enter exponent: ");
                double exp = sc.nextDouble();
                System.out.println("Result: " + Math.pow(base, exp));
            }
            case 3 -> {
                System.out.print("Enter angle (in radians): ");
                double angle = sc.nextDouble();
                System.out.println("Result: " + Math.sin(angle));
            }
            case 4 -> {
                System.out.print("Enter angle (in radians): ");
                double angle = sc.nextDouble();
                System.out.println("Result: " + Math.cos(angle));
            }
            default -> System.out.println("Invalid choice");
        }
    }
}
