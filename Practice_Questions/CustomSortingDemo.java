import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

// Demonstration of Comparable (Natural Ordering) and Comparator (Custom Ordering) in Java
public class CustomSortingDemo {

    // Student class implementing Comparable for default natural ordering (by Roll No)
    static class Student implements Comparable<Student> {
        int rollNo;
        String name;
        double marks;

        public Student(int rollNo, String name, double marks) {
            this.rollNo = rollNo;
            this.name = name;
            this.marks = marks;
        }

        // Natural ordering: ascending order of rollNo
        @Override
        public int compareTo(Student other) {
            return Integer.compare(this.rollNo, other.rollNo);
        }

        @Override
        public String toString() {
            return String.format("[Roll: %d | Name: %-7s | Marks: %.1f]", rollNo, name, marks);
        }
    }

    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();
        students.add(new Student(103, "Rohan", 78.5));
        students.add(new Student(101, "Ananya", 92.0));
        students.add(new Student(104, "Vikas", 85.0));
        students.add(new Student(102, "Pooja", 95.5));

        System.out.println("=== 1. Original Unsorted List ===");
        for (Student s : students) System.out.println(s);

        // 1. Natural Sorting using Comparable (by rollNo)
        Collections.sort(students);
        System.out.println("\n=== 2. Sorted by Roll Number (Comparable - Natural) ===");
        for (Student s : students) System.out.println(s);

        // 2. Custom Sorting using Comparator (by Name alphabetically)
        students.sort(new Comparator<Student>() {
            @Override
            public int compare(Student s1, Student s2) {
                return s1.name.compareTo(s2.name);
            }
        });
        System.out.println("\n=== 3. Sorted by Name Alphabetically (Comparator) ===");
        for (Student s : students) System.out.println(s);

        // 3. Modern Java Lambda Sorting: by Marks Descending (Highest marks first)
        students.sort((s1, s2) -> Double.compare(s2.marks, s1.marks));
        System.out.println("\n=== 4. Sorted by Marks Descending (Lambda Comparator) ===");
        for (Student s : students) System.out.println(s);
    }
}
