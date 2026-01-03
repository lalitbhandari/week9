package week9;


/**
 * Write a description of class k here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
// Child Class: CurrentAccount
class CurrentAccount extends BankAccount {
    // Additional attribute
    private double overdraftLimit;
    
    // Constructor
    public CurrentAccount(String accountNumber, String accountHolderName,
                         double balance, double overdraftLimit) {
        super(accountNumber, accountHolderName, balance);
        this.overdraftLimit = overdraftLimit;
    }// Method to withdraw with overdraft support
    public void withdraw(double amount) {
        if (amount > 0) {
            if (balance + overdraftLimit >= amount) {
                balance -= amount;
                System.out.println("Withdrawn: $" + amount);
                System.out.println("New Balance: $" + balance);
                if (balance < 0) {
                    System.out.println("Warning: Using overdraft facility!");
                }
            } else {
                System.out.println("Insufficient funds! Overdraft limit exceeded.");
                System.out.println("Available: $" + (balance + overdraftLimit));
            }
        } else {
            System.out.println("Invalid withdrawal amount!");
        }
    }// Override displayAccountInfo
    @Override
    public void displayAccountInfo() {
        System.out.println("=== CURRENT ACCOUNT ===");
        super.displayAccountInfo();
        System.out.println("Overdraft Limit: $" + overdraftLimit);
        System.out.println("Available Balance: $" + (balance + overdraftLimit));
    }
}
