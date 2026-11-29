import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

// Demonstration of Modern Java: Lambda Expressions & Built-in Functional Interfaces
public class LambdaDemo {

    // Custom single-method functional interface
    @FunctionalInterface
    interface MathOperation {
        int operate(int a, int b);
    }

    public static void main(String[] args) {

        // 1. Custom Functional Interface with Lambda
        System.out.println("=== 1. Custom Lambda Expressions ===");
        MathOperation addition = (a, b) -> a + b;
        MathOperation multiplication = (a, b) -> a * b;

        System.out.println("Addition (15 + 25)       : " + addition.operate(15, 25));
        System.out.println("Multiplication (6 * 7)   : " + multiplication.operate(6, 7));

        // 2. Built-in: Predicate<T> (Evaluates condition, returns boolean)
        System.out.println("\n=== 2. Predicate<T> (Filter Condition) ===");
        Predicate<Integer> isPositive = n -> n > 0;
        System.out.println("Is 12 positive?  " + isPositive.test(12));
        System.out.println("Is -5 positive?  " + isPositive.test(-5));

        // 3. Built-in: Function<T, R> (Takes T, transforms and returns R)
        System.out.println("\n=== 3. Function<T, R> (Transformation) ===");
        Function<String, Integer> stringLength = str -> str.length();
        System.out.println("Length of 'Java Programming': " + stringLength.apply("Java Programming"));

        // 4. Built-in: Consumer<T> & forEach() Lambda Iteration
        System.out.println("\n=== 4. Consumer<T> with Collection forEach ===");
        List<String> frameworks = Arrays.asList("Spring Boot", "Hibernate", "React", "Docker");

        // Iterating with concise lambda syntax
        frameworks.forEach(item -> System.out.println("Framework: " + item));
    }
}
