package Classes;

public class BankAccount {
    // private field to store balance
    private double balance;

    // Constructor to initialize the balance
    public BankAccount(double initialBalance) {
        if (initialBalance >= 0) {
            balance = initialBalance;
        } else {
            balance = 0;
        }
    }

    // Method to add money to the account
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    // Method to view the current balance
    public double getBalance() {
        return balance;
    }

    // Main method to test the class
    public static void main(String[] args) {
        BankAccount myAccount = new BankAccount(100.50);
        System.out.println("Initial balance: " + myAccount.getBalance());

        myAccount.deposit(50.25);
        System.out.println("Balance after deposit: " + myAccount.getBalance());
    }
}
