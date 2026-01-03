package week9;


/**
 * Write a description of class j here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
// Child Class: SavingsAccount
class SavingsAccount extends BankAccount {
    // Additional attribute
    private double interestRate;
    
    // Constructor
    public SavingsAccount(String accountNumber, String accountHolderName, 
                         double balance, double interestRate) {
        super(accountNumber, accountHolderName, balance);
        this.interestRate = interestRate;
    }
    
    // Method to calculate interest
    public double calculateInterest() {
        double interest = super.getBalance() * interestRate / 100;
        return interest;
    }// Method to add interest to balance
    public void addInterest() {
        double interest = calculateInterest();
        balance += interest;
        System.out.println("Interest Added: $" + interest);
        System.out.println("New Balance: $" + balance);
    }
    
    // Override displayAccountInfo
    @Override
    public void displayAccountInfo() {
        System.out.println("=== SAVINGS ACCOUNT ===");
        super.displayAccountInfo();
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Interest Earned: $" + calculateInterest());
    }
}
