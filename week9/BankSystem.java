package week9;


/**
 * Write a description of class k here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class BankSystem {
    public static void main(String[] args) {
        // Create SavingsAccount object
        SavingsAccount savings = new SavingsAccount(
            "SA001", "Alice Johnson", 10000.0, 5.0
        );
        
        // Create CurrentAccount object
        CurrentAccount current = new CurrentAccount(
            "CA001", "Bob Smith", 5000.0, 2000.0
        );
        
        // Test Savings Account
        System.out.println("========== SAVINGS ACCOUNT OPERATIONS ==========");
        savings.displayAccountInfo();
        System.out.println();
        
        System.out.println("--- Deposit Operation ---");
        savings.deposit(2000.0);
        System.out.println();
        
        System.out.println("--- Add Interest ---");
        savings.addInterest();
        System.out.println();
        
        savings.displayAccountInfo();
        System.out.println();
        
        // Test Current Account
        System.out.println("========== CURRENT ACCOUNT OPERATIONS ==========");
        current.displayAccountInfo();
        System.out.println();
        
        System.out.println("--- Deposit Operation ---");
        current.deposit(1000.0);
        System.out.println();
        
        System.out.println("--- Withdrawal (Normal) ---");
        current.withdraw(3000.0);
        System.out.println();
        
        System.out.println("--- Withdrawal (Using Overdraft) ---");
        current.withdraw(4000.0);
        System.out.println();
        
        System.out.println("--- Attempting Excessive Withdrawal ---");
        current.withdraw(2000.0);
        System.out.println();
        
        current.displayAccountInfo();
    }
}