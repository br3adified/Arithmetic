package arithmetic;

import java.util.Scanner;

public class Arithmetic {
    public static void main(String[] args) {
        ArithmeticBase calculator = new ArithmeticBase();
        Scanner in = new Scanner(System.in);
        
        // Get numbers from user (this is allowed - numbers are data, not operations)
        System.out.print("Enter first number: ");
        double num1 = in.nextDouble();
        
        System.out.print("Enter second number: ");
        double num2 = in.nextDouble();
        
        // Perform ALL operations automatically - NO STRING INPUT FOR OPERATIONS
        System.out.println("\n=== Performing All Arithmetic Operations ===");
        
        // Use enum directly - no user input for operations
        Operation[] allOperations = Operation.values();
        
        for (Operation op : allOperations) {
            calculator.calculate(num1, num2, op);
        }
        
        System.out.println("=== All operations completed ===");
        
        in.close();
    }
}