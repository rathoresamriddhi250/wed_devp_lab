public class BankAccount {
    private String accountNumber;
    private String accountHolderName;
    private double balance;

    // Parameterized constructor
    public BankAccount(String accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    // Deposit money into the account
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be greater than zero.");
            return;
        }

        balance += amount;
        System.out.printf("₹%.2f deposited successfully into account %s.%n",
                amount, accountNumber);
    }

    // Withdraw money if sufficient balance is available
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be greater than zero.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance in account " + accountNumber + ".");
        } else {
            balance -= amount;
            System.out.printf("₹%.2f withdrawn successfully from account %s.%n",
                    amount, accountNumber);
        }
    }

    // Display the current balance
    public void checkBalance() {
        System.out.printf("Current balance: ₹%.2f%n", balance);
    }

    // Display account details
    public void displayDetails() {
        System.out.println("\n----- Account Details -----");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.printf("Current Balance: ₹%.2f%n", balance);
    }
}
