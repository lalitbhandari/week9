package week9;

class PermanentEmployee extends Employee {
    // Additional attributes
    private double hra;  // House Rent Allowance
    private double da;   // Dearness Allowance
    
    // Constructor
    public PermanentEmployee(int employeeId, String name, double basicSalary,
                            double hra, double da) {
        super(employeeId, name, basicSalary);
        this.hra = hra;
        this.da = da;
    }
    // Method to calculate total salary
    public double calculateTotalSalary() {
        double bonus = calculateBonus();
        double total = basicSalary + hra + da + bonus;
        return total;
    }
    
    // Override displayEmployee to show permanent employee details
    @Override
    public void displayEmployee() {
        super.displayEmployee();
        System.out.println("HRA (House Rent Allowance): $" + hra);
        System.out.println("DA (Dearness Allowance): $" + da);
        System.out.println("Bonus: $" + calculateBonus());
        System.out.println("Total Salary: $" + calculateTotalSalary());
    }
}