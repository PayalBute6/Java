import java.util.ArrayList;
import java.util.Collections;

// Demonstration of Java Collections Framework: ArrayList
public class ArrayListDemo {

    public static void main(String[] args) {

        // 1. Creating an ArrayList of Strings
        ArrayList<String> languages = new ArrayList<>();

        // 2. Adding elements (add)
        languages.add("Java");
        languages.add("Python");
        languages.add("C++");
        languages.add("JavaScript");

        System.out.println("=== 1. Initial ArrayList ===");
        System.out.println("Languages: " + languages);
        System.out.println("Total count (size): " + languages.size());

        // 3. Inserting at a specific index
        languages.add(1, "Kotlin");
        System.out.println("\nAfter inserting 'Kotlin' at index 1: " + languages);

        // 4. Accessing and Updating elements (get & set)
        System.out.println("\n=== 2. Access & Modify ===");
        System.out.println("Element at index 0: " + languages.get(0));
        languages.set(2, "Golang"); // Replaces element at index 2
        System.out.println("After replacing index 2 with 'Golang': " + languages);

        // 5. Removing elements
        languages.remove("C++");   // Remove by value
        languages.remove(3);       // Remove by index
        System.out.println("After removals: " + languages);

        // 6. Checking existence
        System.out.println("\n=== 3. Search & Check ===");
        System.out.println("Contains 'Java'? " + languages.contains("Java"));
        System.out.println("Contains 'Ruby'? " + languages.contains("Ruby"));

        // 7. Sorting using Collections utility class
        Collections.sort(languages);
        System.out.println("\n=== 4. Sorted ArrayList (Alphabetical) ===");
        System.out.println("Sorted: " + languages);

        // 8. Iterating using enhanced for-each loop
        System.out.println("\n=== 5. Iteration ===");
        for (String lang : languages) {
            System.out.println("- " + lang);
        }
    }
}
