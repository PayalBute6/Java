import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

// Demonstration of Java Collections Framework: HashSet and Set Operations
public class HashSetDemo {

    public static void main(String[] args) {

        // 1. Basic HashSet: Unordered collection of unique elements
        HashSet<String> fruits = new HashSet<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");
        fruits.add("Apple"); // Duplicate element - will be ignored!

        System.out.println("=== 1. Basic HashSet (No Duplicates) ===");
        System.out.println("Set Contents: " + fruits);
        System.out.println("Total unique items: " + fruits.size());

        // 2. Removing duplicates from a List using a Set
        System.out.println("\n=== 2. Duplicate Removal Technique ===");
        ArrayList<Integer> numbersWithDuplicates = new ArrayList<>(Arrays.asList(1, 2, 3, 2, 4, 1, 5, 3));
        System.out.println("Original List with Duplicates: " + numbersWithDuplicates);

        HashSet<Integer> uniqueNumbers = new HashSet<>(numbersWithDuplicates);
        System.out.println("List after Duplicate Removal: " + uniqueNumbers);

        // 3. Mathematical Set Operations
        Set<Integer> setA = new HashSet<>(Arrays.asList(1, 2, 3, 4, 5));
        Set<Integer> setB = new HashSet<>(Arrays.asList(4, 5, 6, 7, 8));

        System.out.println("\n=== 3. Set Operations ===");
        System.out.println("Set A: " + setA);
        System.out.println("Set B: " + setB);

        // Union (A ∪ B)
        Set<Integer> union = new HashSet<>(setA);
        union.addAll(setB);
        System.out.println("Union (A ∪ B)       : " + union);

        // Intersection (A ∩ B)
        Set<Integer> intersection = new HashSet<>(setA);
        intersection.retainAll(setB);
        System.out.println("Intersection (A ∩ B): " + intersection);

        // Difference (A - B)
        Set<Integer> difference = new HashSet<>(setA);
        difference.removeAll(setB);
        System.out.println("Difference (A - B)  : " + difference);
    }
}
