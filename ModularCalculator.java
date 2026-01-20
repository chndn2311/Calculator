import java.util.Scanner;

public class ModularCalculator {

    // Addition (int)
    static int add(int a, int b) {
        return a + b;
    }

    // Addition (double) - Method Overloading
    static double add(double a, double b) {
        return a + b;
    }

    // Subtraction
    static int subtract(int a, int b) {
        return a - b;
    }

    // Multiplication
    static int multiply(int a, int b) {
        return a * b;
    }

    // Division with exception handling
    static double divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero is not allowed");
        }
        return (double) a / b;
    }

    // Utility method to display result
    static void displayResult(String operation, double result) {
        System.out.println(operation + " Result: " + result);
    }

    // Method to demonstrate pass-by-value
    static void modifyValue(int x) {
        x = x + 10;
        System.out.println("Value inside method: " + x);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Modular Calculator ===");

        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        // Testing methods independently
        displayResult("Addition", add(num1, num2));
        displayResult("Subtraction", subtract(num1, num2));
        displayResult("Multiplication", multiply(num1, num2));

        // Division with try-catch
        try {
            displayResult("Division", divide(num1, num2));
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Method Overloading demonstration
        double sumDouble = add(5.5, 4.5);
        displayResult("Addition (double)", sumDouble);

        // Pass-by-value demonstration
        System.out.println("\nBefore method call: " + num1);
        modifyValue(num1);
        System.out.println("After method call: " + num1);

        sc.close();
    }
}
