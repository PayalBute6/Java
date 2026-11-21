// Demonstration of 1D Array operations in Java
public class ArrayBasicsDemo {

    public static void main(String[] args) {

        // 1. Declaration and Initialization of an Array
        int[] numbers = {12, 45, 7, 23, 56, 89, 34};

        System.out.println("=== Array Basics Demonstration ===");
        System.out.println("Array Length: " + numbers.length);

        // 2. Traversing an Array with Enhanced For Loop
        System.out.print("Array Elements: ");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();

        // 3. Calculating Sum, Average, Maximum, and Minimum
        int sum = 0;
        int max = numbers[0];
        int min = numbers[0];

        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];

            // Finding Maximum
            if (numbers[i] > max) {
                max = numbers[i];
            }

            // Finding Minimum
            if (numbers[i] < min) {
                min = numbers[i];
            }
        }

        double average = (double) sum / numbers.length;

        System.out.println("\n=== Calculations ===");
        System.out.println("Sum     : " + sum);
        System.out.printf("Average : %.2f\n", average);
        System.out.println("Maximum : " + max);
        System.out.println("Minimum : " + min);
    }
}
