// Demonstration of Encapsulation (Data Hiding, Getters, and Setters) in Java
public class EncapsulationDemo {

    // Encapsulated class: private fields, public accessors and mutators
    static class BankAccount {
        private String accountNumber;
        private String accountHolder;
        private double balance;

        // Constructor
        public BankAccount(String accountNumber, String accountHolder, double initialBalance) {
            this.accountNumber = accountNumber;
            this.accountHolder = accountHolder;
            if (initialBalance >= 0) {
                this.balance = initialBalance;
            } else {
                System.out.println("Warning: Initial balance cannot be negative. Setting to $0.");
                this.balance = 0.0;
            }
        }

        // Getter for accountNumber (Read-only access)
        public String getAccountNumber() {
            return accountNumber;
        }

        // Getter for accountHolder
        public String getAccountHolder() {
            return accountHolder;
        }

        // Setter for accountHolder
        public void setAccountHolder(String accountHolder) {
            if (accountHolder != null && !accountHolder.trim().isEmpty()) {
                this.accountHolder = accountHolder;
            } else {
                System.out.println("Error: Name cannot be empty.");
            }
        }

        // Getter for balance
        public double getBalance() {
            return balance;
        }

        // Method to deposit money with validation
        public void deposit(double amount) {
            if (amount > 0) {
                balance += amount;
                System.out.println("Deposited: $" + amount + " | New Balance: $" + balance);
            } else {
                System.out.println("Error: Deposit amount must be positive.");
            }
        }

        // Method to withdraw money with validation
        public void withdraw(double amount) {
            if (amount <= 0) {
                System.out.println("Error: Withdrawal amount must be positive.");
            } else if (amount > balance) {
                System.out.println("Error: Insufficient funds! Current balance: $" + balance);
            } else {
                balance -= amount;
                System.out.println("Withdrawn: $" + amount + " | Remaining Balance: $" + balance);
            }
        }
    }

    public static void main(String[] args) {

        System.out.println("=== 1. Creating Encapsulated Account ===");
        BankAccount acc = new BankAccount("SB-10023", "Priya Sharma", 500.0);
        System.out.println("Account Number : " + acc.getAccountNumber());
        System.out.println("Account Holder : " + acc.getAccountHolder());
        System.out.println("Initial Balance: $" + acc.getBalance());

        System.out.println("\n=== 2. Valid Transactions ===");
        acc.deposit(250.0);
        acc.withdraw(150.0);

        System.out.println("\n=== 3. Invalid Transactions (Validation in Action) ===");
        acc.deposit(-50.0);
        acc.withdraw(1000.0);

        System.out.println("\nFinal Account Balance: $" + acc.getBalance());
    }
}
