// Demonstration of user-defined methods, parameters, return types, and overloading
public class MethodsDemo {

    // 1. Method without return value (void)
    static void greetUser(String username) {
        System.out.println("Hello, " + username + "! Welcome to Java Practice.");
    }

    // 2. Method with return value (calculating square)
    static int calculateSquare(int number) {
        return number * number;
    }

    // 3. Method with boolean return (checking even/odd)
    static boolean isEven(int number) {
        return number % 2 == 0;
    }

    // 4. Method Overloading: add two integers
    static int add(int a, int b) {
        return a + b;
    }

    // Method Overloading: add three integers
    static int add(int a, int b, int c) {
        return a + b + c;
    }

    // Method Overloading: add two double numbers
    static double add(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {

        System.out.println("=== 1. Void Method Call ===");
        greetUser("Student");

        System.out.println("\n=== 2. Method with Return Value ===");
        int num = 7;
        System.out.println("Square of " + num + " = " + calculateSquare(num));
        System.out.println("Is " + num + " even? " + isEven(num));

        System.out.println("\n=== 3. Method Overloading Demonstration ===");
        System.out.println("add(10, 20)          = " + add(10, 20));
        System.out.println("add(10, 20, 30)      = " + add(10, 20, 30));
        System.out.println("add(12.5, 7.5)       = " + add(12.5, 7.5));
    }
}
