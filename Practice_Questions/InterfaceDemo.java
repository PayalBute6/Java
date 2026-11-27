// Demonstration of Interfaces and Polymorphism in Java
public class InterfaceDemo {

    // Interface definition
    interface Shape {
        // Abstract methods (implicitly public abstract)
        double area();
        double perimeter();

        // Default method (introduced in Java 8)
        default void printShapeType(String shapeName) {
            System.out.println("Calculating dimensions for: " + shapeName);
        }
    }

    // Implementing Class 1: Circle
    static class Circle implements Shape {
        private double radius;

        public Circle(double radius) {
            this.radius = radius;
        }


        @Override
        public double area() {
            return Math.PI * radius * radius;
        }

        @Override
        public double perimeter() {
            return 2 * Math.PI * radius;
        }
    }

    // Implementing Class 2: Rectangle
    static class Rectangle implements Shape {
        private double width;
        private double height;

        public Rectangle(double width, double height) {
            this.width = width;
            this.height = height;
        }

        @Override
        public double area() {
            return width * height;
        }

        @Override
        public double perimeter() {
            return 2 * (width + height);
        }
    }

    public static void main(String[] args) {

        System.out.println("=== 1. Interface Implementation: Circle ===");
        Shape circle = new Circle(5.0);
        circle.printShapeType("Circle (Radius: 5.0)");
        System.out.printf("Area      : %.2f\n", circle.area());
        System.out.printf("Perimeter : %.2f\n", circle.perimeter());

        System.out.println("\n=== 2. Interface Implementation: Rectangle ===");
        Shape rectangle = new Rectangle(4.0, 6.0);
        rectangle.printShapeType("Rectangle (4.0 x 6.0)");
        System.out.printf("Area      : %.2f\n", rectangle.area());
        System.out.printf("Perimeter : %.2f\n", rectangle.perimeter());

        System.out.println("\n=== 3. Polymorphic Array of Shapes ===");
        Shape[] shapes = {new Circle(3.0), new Rectangle(2.0, 5.0), new Circle(7.0)};
        for (int i = 0; i < shapes.length; i++) {
            System.out.printf("Shape %d Area: %.2f\n", (i + 1), shapes[i].area());
        }
    }
}
