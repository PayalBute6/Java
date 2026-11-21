// Demonstration of decision-making statements in Java (if-else, switch, and ternary operator)
public class ConditionalsDemo {

    public static void main(String[] args) {

        int score = 85;

        // 1. IF - ELSE IF - ELSE Ladder
        System.out.println("=== 1. If - Else If - Else Ladder ===");
        if (score >= 90) {
            System.out.println("Grade: A (Excellent)");
        } else if (score >= 75) {
            System.out.println("Grade: B (Good)");
        } else if (score >= 50) {
            System.out.println("Grade: C (Average)");
        } else {
            System.out.println("Grade: F (Fail)");
        }

        // 2. TERNARY OPERATOR (Shorthand for simple if-else)
        // Syntax: (condition) ? value_if_true : value_if_false;
        System.out.println("\n=== 2. Ternary Operator ===");
        String result = (score >= 50) ? "Passed" : "Failed";
        System.out.println("Result: " + result);

        // 3. SWITCH STATEMENT
        System.out.println("\n=== 3. Switch Statement ===");
        int day = 3;
        String dayName;

        switch (day) {
            case 1:
                dayName = "Monday";
                break;
            case 2:
                dayName = "Tuesday";
                break;
            case 3:
                dayName = "Wednesday";
                break;
            case 4:
                dayName = "Thursday";
                break;
            case 5:
                dayName = "Friday";
                break;
            case 6:
                dayName = "Saturday";
                break;
            case 7:
                dayName = "Sunday";
                break;
            default:
                dayName = "Invalid Day";
                break;
        }

        System.out.println("Day " + day + " is: " + dayName);
    }
}
