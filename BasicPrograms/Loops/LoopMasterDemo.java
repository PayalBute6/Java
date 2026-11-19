package BasicPrograms.Loops;

public class LoopMasterDemo {

    public static void main(String[] args) {

        // 1. FOR LOOP - Best when you know the number of iterations in advance
        System.out.println("--- 1. For Loop (1 to 5) ---");
        for (int i = 1; i <= 5; i++) {
            System.out.println("Count: " + i);
        }

        // 2. WHILE LOOP - Best when you loop based on a condition (checks before running)
        System.out.println("\n--- 2. While Loop (1 to 5) ---");
        int j = 1;
        while (j <= 5) {
            System.out.println("Count: " + j);
            j++;
        }

        // 3. DO-WHILE LOOP - Always runs at least once (checks condition at the end)
        System.out.println("\n--- 3. Do-While Loop (1 to 5) ---");
        int k = 1;
        do {
            System.out.println("Count: " + k);
            k++;
        } while (k <= 5);

        // 4. FOR-EACH (Enhanced For) LOOP - Simplest way to read every element in an array
        System.out.println("\n--- 4. For-Each Loop (Array) ---");
        String[] fruits = {"Apple", "Banana", "Cherry", "Mango"};
        for (String fruit : fruits) {
            System.out.println("Fruit: " + fruit);
        }
    }
}
