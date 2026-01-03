package week9;


/**
 * Write a description of class h here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
// Child Class: ContractEmployee
class ContractEmployee extends Employee {
    // Additional attribute
    private int workingDays;
    
    // Constructor
    public ContractEmployee(int employeeId, String name, double basicSalary,
                           int workingDays) {
        super(employeeId, name, basicSalary);
        this.workingDays = workingDays;
    }
    
    // Method to calculate total salary based on working days
    public double calculateTotalSalary() {
        double total = basicSalary * workingDays;
        return total;
    }// Override displayEmployee to show contract employee details
    @Override
    public void displayEmployee() {
        super.displayEmployee();
        System.out.println("Working Days: " + workingDays);
        System.out.println("Total Salary: $" + calculateTotalSalary());
    }
}