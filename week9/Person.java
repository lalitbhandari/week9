package week9;


/**
 * Write a description of class j here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
// Parent Class: Person
class Person {
    // Attributes
    protected int id;
    protected String name;
    protected double basicSalary;
    
    // Static attribute - shared by all Person objects
    static String collegeName = "Springfield College";
    
    // Constructor
    public Person(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }
     // Method to calculate annual salary
    public double calculateAnnualSalary() {
        double annual = basicSalary * 12;
        return annual;
    }
    
    // Method to display person information
    public void displayInfo() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: $" + basicSalary);
        System.out.println("College Name: " + collegeName);
    }
}