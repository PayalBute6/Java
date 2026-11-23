// Introduction to Classes, Objects, and Constructors in Java
public class ClassAndObjectDemo {

    // Blueprint / Class definition
    static class Book {
        String title;
        String author;
        double price;

        // Default Constructor
        Book() {
            this.title = "Untitled";
            this.author = "Unknown";
            this.price = 0.0;
        }

        // Parameterized Constructor
        Book(String title, String author, double price) {
            this.title = title;
            this.author = author;
            this.price = price;
        }

        // Method to display book information
        void displayDetails() {
            System.out.println("Title : " + title);
            System.out.println("Author: " + author);
            System.out.println("Price : $" + price);
            System.out.println("---------------------------");
        }
    }

    public static void main(String[] args) {

        System.out.println("=== 1. Object Created with Default Constructor ===");
        Book book1 = new Book();
        book1.displayDetails();

        System.out.println("=== 2. Objects Created with Parameterized Constructor ===");
        Book book2 = new Book("Effective Java", "Joshua Bloch", 45.00);
        Book book3 = new Book("Clean Code", "Robert C. Martin", 42.50);

        book2.displayDetails();
        book3.displayDetails();
    }
}
