public class Main {
    public static void main(String[] args) {
        // Create two independent bank accounts
        BankAccount account1 = new BankAccount("1001", "Aarav Sharma", 5000.00);
        BankAccount account2 = new BankAccount("1002", "Ananya Verma", 3000.00);

        System.out.println("===== BANK ACCOUNT MANAGEMENT SYSTEM =====");

        // Operations on the first account
        System.out.println("\n--- Account 1 Operations ---");
        account1.deposit(1500.00);
        account1.withdraw(2000.00);
        account1.checkBalance();

        // Operations on the second account
        System.out.println("\n--- Account 2 Operations ---");
        account2.deposit(1000.00);
        account2.withdraw(5000.00); // Demonstrates insufficient balance
        account2.withdraw(500.00);
        account2.checkBalance();

        // Display final details of both accounts
        System.out.println("\n===== FINAL ACCOUNT DETAILS =====");
        account1.displayDetails();
        account2.displayDetails();
    }
}
