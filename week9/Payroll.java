package week9;


/**
 * Write a description of class h here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
// Payroll class - Main class to test the system
public class Payroll {
    public static void main(String[] args) {
        // Create PermanentEmployee object
        PermanentEmployee permanentEmp = new PermanentEmployee(
            101, "Alice Johnson", 5000.0, 1500.0, 1000.0
        );
        
        // Create ContractEmployee object
        ContractEmployee contractEmp = new ContractEmployee(
            202, "Bob Smith", 200.0, 22
        );
        
        // Display Permanent Employee information
        System.out.println("========== PERMANENT EMPLOYEE ==========");
        permanentEmp.displayEmployee();
        
        System.out.println();
        // Display Contract Employee information
        System.out.println("========== CONTRACT EMPLOYEE ==========");
        contractEmp.displayEmployee();
    }
}