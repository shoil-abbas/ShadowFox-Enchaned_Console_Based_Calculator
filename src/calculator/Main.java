package calculator;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        BasicCalculator basic = new BasicCalculator();
        ScientificCalculator sci = new ScientificCalculator();
        UnitConverter converter = new UnitConverter();

        int choice;
        do {
            System.out.println("\n=== Enhanced Console Calculator ===");
            System.out.println("1. Basic Arithmetic");
            System.out.println("2. Scientific Calculations");
            System.out.println("3. Unit Conversions");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> basic.menu();
                case 2 -> sci.menu();
                case 3 -> converter.menu();
                case 4 -> System.out.println("Exiting... Thank you!");
                default -> System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 4);
        sc.close();
    }
    
}
