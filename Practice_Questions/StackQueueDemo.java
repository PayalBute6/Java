import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

// Demonstration of Stack (LIFO) and Queue (FIFO) Data Structures in Java
public class StackQueueDemo {

    public static void main(String[] args) {

        // 1. STACK: Last-In, First-Out (LIFO) using Deque (preferred modern approach)
        System.out.println("=== 1. Stack Demonstration (LIFO) ===");
        Deque<String> actionStack = new ArrayDeque<>();

        // Push operations
        actionStack.push("Type 'Hello'");
        actionStack.push("Bold text");
        actionStack.push("Change color to red");

        System.out.println("Stack state (top to bottom): " + actionStack);
        System.out.println("Top element (peek): " + actionStack.peek());

        // Pop operations (Undo behavior)
        System.out.println("Undo action (pop): " + actionStack.pop());
        System.out.println("Undo action (pop): " + actionStack.pop());
        System.out.println("Remaining on stack: " + actionStack);

        // 2. QUEUE: First-In, First-Out (FIFO) using LinkedList
        System.out.println("\n=== 2. Queue Demonstration (FIFO) ===");
        Queue<String> printQueue = new LinkedList<>();

        // Enqueue operations (offer)
        printQueue.offer("Document_1.pdf");
        printQueue.offer("Photo_Album.jpg");
        printQueue.offer("Resume.docx");

        System.out.println("Queue state (front to back): " + printQueue);
        System.out.println("Front element (peek): " + printQueue.peek());

        // Dequeue operations (poll)
        System.out.println("Processing print job (poll): " + printQueue.poll());
        System.out.println("Processing print job (poll): " + printQueue.poll());
        System.out.println("Pending print jobs: " + printQueue);
        System.out.println("Is queue empty? " + printQueue.isEmpty());
    }
}
