// Demonstration of Inheritance, Method Overriding, and the 'super' Keyword in Java

public class InheritanceDemo {

    // Superclass / Parent Class
    static class Employee {
        protected String name;
        protected int id;
        protected double basicSalary;

        public Employee(String name, int id, double basicSalary) {
            this.name = name;
            this.id = id;
            this.basicSalary = basicSalary;
        }

        // Method to be overridden
        public double calculateSalary() {
            return basicSalary;
        }

        public void displayInfo() {
            System.out.println("ID    : " + id);
            System.out.println("Name  : " + name);
            System.out.println("Salary: $" + calculateSalary());
        }
    }

    // Subclass / Child Class (Single Inheritance)
    static class Manager extends Employee {
        private double bonus;

        public Manager(String name, int id, double basicSalary, double bonus) {
            // Calling parent constructor
            super(name, id, basicSalary);
            this.bonus = bonus;
        }

        // Method Overriding: Runtime Polymorphism
        @Override
        public double calculateSalary() {
            // Reusing parent logic via super
            return super.calculateSalary() + bonus;
        }

        @Override
        public void displayInfo() {
            super.displayInfo();
            System.out.println("Role  : Manager (Bonus included: $" + bonus + ")");
        }
    }

    // Subclass / Child Class (Hierarchical Inheritance)
    static class Developer extends Employee {
        private String programmingLanguage;

        public Developer(String name, int id, double basicSalary, String programmingLanguage) {
            super(name, id, basicSalary);
            this.programmingLanguage = programmingLanguage;
        }

        @Override
        public void displayInfo() {
            super.displayInfo();
            System.out.println("Role  : Developer (Language: " + programmingLanguage + ")");
        }
    }

    public static void main(String[] args) {

        System.out.println("=== 1. Regular Employee (Parent) ===");
        Employee emp = new Employee("Amit Verma", 101, 50000.0);
        emp.displayInfo();

        System.out.println("\n=== 2. Manager (Child - Overridden Salary) ===");
        Manager mgr = new Manager("Sneha Kapoor", 102, 75000.0, 15000.0);
        mgr.displayInfo();

        System.out.println("\n=== 3. Developer (Child - Extended Attributes) ===");
        Developer dev = new Developer("Rahul Deshmukh", 103, 60000.0, "Java & Spring");
        dev.displayInfo();

        System.out.println("\n=== 4. Polymorphism in Action (Parent Reference -> Child Object) ===");
        Employee polyEmp = new Manager("Kavita Rao", 104, 80000.0, 20000.0);
        System.out.println("Calculated Salary via Employee reference: $" + polyEmp.calculateSalary());
    }
}
