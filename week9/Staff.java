package week9;


/**
 * Write a description of class j here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
// Child Class: Staff
class Staff extends Person {
    // Additional attributes
    private int workingHours;
    private double ratePerHour;
    
    // Constructor
    public Staff(int id, String name, double basicSalary, int workingHours, double ratePerHour) {
        super(id, name, basicSalary);
        this.workingHours = workingHours;
        this.ratePerHour = ratePerHour;
    }
    
    // Method to calculate salary based on working hours
    public double calculateSalary() {
        double salary = workingHours * ratePerHour;
        return salary;
    }
    // Override displayInfo to show staff-specific details
    @Override
    public void displayInfo() {
        System.out.println("=== STAFF DETAILS ===");
        super.displayInfo();
        System.out.println("Working Hours: " + workingHours);
        System.out.println("Rate Per Hour: $" + ratePerHour);
        System.out.println("Total Salary: $" + calculateSalary());
    }
}