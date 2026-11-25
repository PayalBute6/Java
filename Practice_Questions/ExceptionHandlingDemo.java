// Demonstration of Exception Handling (try, catch, finally, and throw) in Java
public class ExceptionHandlingDemo {

    // Method demonstrating input validation and throwing an exception
    static void checkEligibility(int age) {
        if (age < 18) {
            // Throw an ArithmeticException explicitly
            throw new ArithmeticException("Access denied - You must be at least 18 years old.");
        } else {
            System.out.println("Access granted - Eligible to register!");
        }
    }

    public static void main(String[] args) {

        // 1. Handling ArithmeticException (Division by Zero)
        System.out.println("=== 1. Handling ArithmeticException ===");
        try {
            int numerator = 50;
            int denominator = 0;
            int result = numerator / denominator;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Caught Exception: Division by zero is not permitted!");
        }

        // 2. Handling ArrayIndexOutOfBoundsException
        System.out.println("\n=== 2. Handling ArrayIndexOutOfBoundsException ===");
        try {
            int[] numbers = {10, 20, 30};
            System.out.println("Accessing valid index 1  : " + numbers[1]);
            System.out.println("Accessing invalid index 5: " + numbers[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught Exception: Array index is out of bounds!");
        }

        // 3. Demonstrating try-catch-finally block
        System.out.println("\n=== 3. Try-Catch-Finally Execution ===");
        try {
            String str = null;
            System.out.println("String length: " + str.length());
        } catch (NullPointerException e) {
            System.out.println("Caught Exception: Attempted to call method on a null reference.");
        } finally {
            System.out.println("Finally block: This block ALWAYS executes, regardless of errors.");
        }

        // 4. Custom validation using throw
        System.out.println("\n=== 4. Explicit Exception Throwing ===");
        try {
            checkEligibility(16);
        } catch (ArithmeticException e) {
            System.out.println("Validation Error: " + e.getMessage());
        }

        System.out.println("\nProgram execution completed safely!");
    }
}
