import java.util.HashMap;
import java.util.Map;

// Demonstration of Java Collections Framework: HashMap (Key-Value Pairs)
public class HashMapDemo {

    public static void main(String[] args) {

        // 1. Creating a HashMap (Student Name -> Marks)
        HashMap<String, Integer> studentMarks = new HashMap<>();

        // 2. Inserting key-value pairs (put)
        studentMarks.put("Aarav", 88);
        studentMarks.put("Pooja", 94);
        studentMarks.put("Rohan", 76);
        studentMarks.put("Sneha", 91);

        System.out.println("=== 1. Student Marks Map ===");
        System.out.println("Map Contents: " + studentMarks);
        System.out.println("Total Students (size): " + studentMarks.size());

        // 3. Accessing values (get)
        System.out.println("\n=== 2. Lookup & Retrieval ===");
        String queryStudent = "Pooja";
        System.out.println("Marks of " + queryStudent + ": " + studentMarks.get(queryStudent));
        System.out.println("Marks of 'Unknown': " + studentMarks.getOrDefault("Unknown", 0));

        // 4. Checking keys and values
        System.out.println("\n=== 3. Verification ===");
        System.out.println("Contains key 'Rohan'? " + studentMarks.containsKey("Rohan"));
        System.out.println("Contains marks 100?    " + studentMarks.containsValue(100));

        // 5. Updating an existing key
        studentMarks.put("Rohan", 82); // Overwrites previous value 76
        System.out.println("Updated marks for Rohan: " + studentMarks.get("Rohan"));

        // 6. Iterating through Map entries (Key-Value pairs)
        System.out.println("\n=== 4. Iterating Through Map Entries ===");
        for (Map.Entry<String, Integer> entry : studentMarks.entrySet()) {
            System.out.println("Student: " + entry.getKey() + " -> Score: " + entry.getValue());
        }

        // 7. Removing a key
        studentMarks.remove("Aarav");
        System.out.println("\nAfter removing 'Aarav': " + studentMarks.keySet());
    }
}
