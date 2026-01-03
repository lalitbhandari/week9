package week9;


/**
 * Write a description of class j here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
// Parent Class: BankAccount
class BankAccount {
    // Attributes
    protected String accountNumber;
    protected String accountHolderName;
    protected double balance;
    
    // Constructor
    public BankAccount(String accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }
// Method to deposit amount
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount);
            System.out.println("New Balance: $" + balance);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    } // Method to get current balance
    public double getBalance() {
        return balance;
    }
    
    // Method to display account information
    public void displayAccountInfo() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Balance: $" + balance);
    }
}