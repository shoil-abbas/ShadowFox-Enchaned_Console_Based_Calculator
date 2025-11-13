package calculator;
import java.util.Scanner;

public class BasicCalculator {
    Scanner sc = new Scanner(System.in);

    public void menu(){
        System.out.println("--- Basic Arithmetic Calculator ---");
        System.out.println("1. Addition\n2. Subtraction\n3. Multiplication\n4. Division");
        System.out.println("Enter your choice : ");
        int ch = sc.nextInt();

        System.out.print("Enter first number: ");
        double a = sc.nextDouble();
        System.out.print("Enter second number: ");
        double b = sc.nextDouble();

        switch (ch) {
            case 1 -> System.out.println("Result: " + (a + b));
            case 2 -> System.out.println("Result: " + (a - b));
            case 3 -> System.out.println("Result: " + (a * b));
            case 4 -> {
                if (b != 0) System.out.println("Result: " + (a / b));
                else System.out.println("Error: Division by zero");
            }
            default -> System.out.println("Invalid choice");
        }

    }
}
