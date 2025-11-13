# Enhanced Console-Based Calculator

A simple, menu-driven console application built in Java that provides basic arithmetic operations, scientific calculations, and unit conversions.

## Features

### Basic Arithmetic
- Addition
- Subtraction
- Multiplication
- Division (with division by zero check)

### Scientific Calculations
- Square Root
- Power (base^exponent)
- Sine (angle in radians)
- Cosine (angle in radians)

### Unit Conversions
- Temperature: Celsius to Fahrenheit and vice versa
- Currency: USD to INR and INR to USD (using a fixed exchange rate of 1 USD = 83 INR)

## Prerequisites

- Java Development Kit (JDK) 8 or higher installed on your system.

## Installation and Setup

1. Clone or download the project files to your local machine.
2. Navigate to the project directory:
3. Compile the Java files:
   ```
   javac src/calculator/*.java
   ```
4. Run the application:
   ```
   java -cp src calculator.Main
   ```

## Usage

Upon running the application, you will be presented with a main menu:

```
=== Enhanced Console Calculator ===
1. Basic Arithmetic
2. Scientific Calculations
3. Unit Conversions
4. Exit
Enter your choice:
```

- Select the desired option by entering the corresponding number.
- Follow the on-screen prompts to input values and view results.
- Choose option 4 to exit the application.

### Example Usage

1. **Basic Arithmetic**: Choose 1, then select an operation (e.g., 1 for Addition), enter two numbers, and see the result.
2. **Scientific Calculations**: Choose 2, select a function (e.g., 1 for Square Root), enter the required value(s), and view the result.
3. **Unit Conversions**: Choose 3, select a category (e.g., 1 for Temperature), choose the conversion type, enter the value, and see the converted result.

## Project Structure

- `src/calculator/Main.java`: Entry point of the application with the main menu.
- `src/calculator/BasicCalculator.java`: Handles basic arithmetic operations.
- `src/calculator/ScientificCalculator.java`: Handles scientific calculations using Java's Math library.
- `src/calculator/UnitConverter.java`: Handles unit conversions for temperature and currency.

## Contributing

Feel free to fork the repository and submit pull requests for improvements or additional features.

## License

This project is open-source and available under the MIT License.
