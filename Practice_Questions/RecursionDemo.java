// Demonstration of Recursion (Base Case and Recursive Calls) in Java
public class RecursionDemo {

    // 1. Recursive Factorial: n! = n * (n-1)!
    static int factorial(int n) {
        // Base case: 0! = 1 and 1! = 1
        if (n <= 1) {
            return 1;
        }
        // Recursive step
        return n * factorial(n - 1);
    }

    // 2. Recursive Fibonacci: fib(n) = fib(n-1) + fib(n-2)
    static int fibonacci(int n) {
        // Base cases
        if (n <= 0) return 0;
        if (n == 1) return 1;
        // Recursive step
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // 3. Recursive Sum of First N Natural Numbers
    static int sumOfNaturalNumbers(int n) {
        // Base case
        if (n <= 1) {
            return n;
        }
        // Recursive step
        return n + sumOfNaturalNumbers(n - 1);
    }

    public static void main(String[] args) {

        System.out.println("=== 1. Factorial using Recursion ===");
        int num = 5;
        System.out.println("Factorial of " + num + " (" + num + "!) = " + factorial(num));

        System.out.println("\n=== 2. Sum of First N Numbers using Recursion ===");
        int n = 10;
        System.out.println("Sum of numbers from 1 to " + n + " = " + sumOfNaturalNumbers(n));

        System.out.println("\n=== 3. Fibonacci Series using Recursion ===");
        int terms = 7;
        System.out.print("First " + terms + " Fibonacci numbers: ");
        for (int i = 0; i < terms; i++) {
            System.out.print(fibonacci(i) + " ");
        }
        System.out.println();
    }
}
