// Demonstration of common nested loop patterns in Java
public class PatternDemo {

    public static void main(String[] args) {

        System.out.println("--- 1. Right Triangle Star Pattern ---");
        // Output:
        // * 
        // * * 
        // * * * 
        // * * * * 
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        System.out.println("\n--- 2. Number Triangle Pattern ---");
        // Output:
        // 1 
        // 1 2 
        // 1 2 3 
        // 1 2 3 4 
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }

        System.out.println("\n--- 3. Inverted Star Pattern ---");
        // Output:
        // * * * * 
        // * * * 
        // * * 
        // * 
        for (int i = 4; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
