package week9;


/**
 * Write a description of class j here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
//Child Class: Teacher
class Teacher extends Person {
    // Additional attributes
    private String subject;
    private double bonus;
    
    // Constructor
    public Teacher(int id, String name, double basicSalary, String subject, double bonus) {
        super(id, name, basicSalary);
        this.subject = subject;
        this.bonus = bonus;
    }
    
    // Override calculateAnnualSalary method
    @Override
    public double calculateAnnualSalary() {
        // Call parent method using super and add bonus
        return super.calculateAnnualSalary() + bonus;
    }// Override displayInfo to show teacher-specific details
    @Override
    public void displayInfo() {
        System.out.println("=== TEACHER DETAILS ===");
        super.displayInfo();
        System.out.println("Subject: " + subject);
        System.out.println("Bonus: $" + bonus);
        System.out.println("Annual Salary: $" + calculateAnnualSalary());
    }
}