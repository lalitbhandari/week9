package week9;


/**
 * Write a description of class j here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
//Main class to test the School App System
public class SchoolApp {
    public static void main(String[] args) {
        // Print static collegeName
        System.out.println("========================================");
        System.out.println("COLLEGE NAME: " + Person.collegeName);
        System.out.println("========================================");
        System.out.println();
        
        // Create Teacher object
        Teacher teacher = new Teacher(101, "Dr. Emily Carter", 5000.0, "Mathematics", 3000.0);
        
        // Create Staff object
        Staff staff = new Staff(201, "John Williams", 2000.0, 160, 25.0);
        
        // Display Teacher information and annual salary
        teacher.displayInfo();
        System.out.println();
        
        // Display Staff information and salary
        staff.displayInfo();
        System.out.println();
        
        // Additional demonstration of calculations
        System.out.println("========================================");
        System.out.println("SALARY SUMMARY");
        System.out.println("========================================");
        System.out.println("Teacher Annual Salary: $" + teacher.calculateAnnualSalary());
        System.out.println("Staff Total Salary: $" + staff.calculateSalary());
        System.out.println();
        
        // Demonstrate static variable - shared across all objects
        System.out.println("========================================");
        System.out.println("STATIC VARIABLE DEMONSTRATION");
        System.out.println("========================================");
        System.out.println("College Name (via Teacher): " + Teacher.collegeName);
        System.out.println("College Name (via Staff): " + Staff.collegeName);
        System.out.println("College Name (via Person): " + Person.collegeName);
        
        // Change static variable - affects all classes
        System.out.println("\nChanging college name...");
        Person.collegeName = "Riverside College";
        System.out.println("New College Name (via Teacher): " + Teacher.collegeName);
        System.out.println("New College Name (via Staff): " + Staff.collegeName);
    }
}