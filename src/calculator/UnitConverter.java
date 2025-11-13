package calculator;
import java.util.Scanner;

public class UnitConverter {
    Scanner sc = new Scanner(System.in);

    public void menu() {
        System.out.println("\n-- Unit Conversions --");
        System.out.println("1. Temperature\n2. Currency");
        System.out.print("Enter your choice: ");
        int ch = sc.nextInt();

        switch (ch) {
            case 1 -> convertTemperature();
            case 2 -> convertCurrency();
            default -> System.out.println("Invalid choice");
        }
    }

    void convertTemperature() {
        System.out.println("1. Celsius to Fahrenheit\n2. Fahrenheit to Celsius");
        int c = sc.nextInt();
        System.out.print("Enter value: ");
        double val = sc.nextDouble();
        if (c == 1)
            System.out.println("Result: " + ((val * 9/5) + 32) + " °F");
        else if (c == 2)
            System.out.println("Result: " + ((val - 32) * 5/9) + " °C");
        else
            System.out.println("Invalid choice");
    }

    void convertCurrency() {
        double rate = 83.0; // 1 USD = 83 INR
        System.out.println("1. USD to INR\n2. INR to USD");
        int c = sc.nextInt();
        System.out.print("Enter amount: ");
        double amt = sc.nextDouble();
        if (c == 1)
            System.out.println("Result: ₹" + (amt * rate));
        else if (c == 2)
            System.out.println("Result: $" + (amt / rate));
        else
            System.out.println("Invalid choice");
    }
}
