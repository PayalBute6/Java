// Comprehensive demonstration of essential String methods in Java
public class StringMethodsDemo {

    public static void main(String[] args) {

        String text = "  Java Programming Masterclass  ";

        System.out.println("=== 1. Basic String Information ===");
        System.out.println("Original String     : [" + text + "]");
        System.out.println("Length with spaces  : " + text.length());

        // Trimming whitespace
        String trimmed = text.trim();
        System.out.println("Trimmed String      : [" + trimmed + "]");
        System.out.println("Length after trim   : " + trimmed.length());

        System.out.println("\n=== 2. Character Extraction & Substrings ===");
        System.out.println("Character at index 0: " + trimmed.charAt(0));
        System.out.println("Substring (0 to 4)  : " + trimmed.substring(0, 4));
        System.out.println("Substring from 5    : " + trimmed.substring(5));

        System.out.println("\n=== 3. Case Conversion & Replacement ===");
        System.out.println("To Uppercase        : " + trimmed.toUpperCase());
        System.out.println("To Lowercase        : " + trimmed.toLowerCase());
        System.out.println("Replaced 'Java'     : " + trimmed.replace("Java", "Core Java"));

        System.out.println("\n=== 4. Searching & Verification ===");
        System.out.println("Contains 'Program'  : " + trimmed.contains("Program"));
        System.out.println("Starts with 'Java'  : " + trimmed.startsWith("Java"));
        System.out.println("Ends with 'class'   : " + trimmed.endsWith("class"));
        System.out.println("Index of 'Master'   : " + trimmed.indexOf("Master"));

        System.out.println("\n=== 5. String Comparison (equals vs ==) ===");
        String s1 = "Hello";
        String s2 = "Hello";
        String s3 = new String("Hello");

        System.out.println("s1 == s2 (String Pool)         : " + (s1 == s2));       // true
        System.out.println("s1 == s3 (Heap vs Pool)        : " + (s1 == s3));       // false
        System.out.println("s1.equals(s3) (Content Check)  : " + s1.equals(s3));    // true
        System.out.println("s1.equalsIgnoreCase('HELLO')   : " + s1.equalsIgnoreCase("HELLO"));
    }
}
