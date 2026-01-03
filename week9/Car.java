package week9;


/**
 * Write a description of class car here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Car extends Vehicle {
    // Additional attributes
    private int numberOfDoors;
    private String fuelType;
    
    // Constructor
    public Car(int vehicleId, String brand, double basePrice, 
               int numberOfDoors, String fuelType) {
        super(vehicleId, brand, basePrice);
        this.numberOfDoors = numberOfDoors;
        this.fuelType = fuelType;
    }@Override
    public void displayVehicleInfo() {
        super.displayVehicleInfo();
        System.out.println("Number of Doors: " + numberOfDoors);
        System.out.println("Fuel Type: " + fuelType);
    }
    
    // Method to calculate final price with luxury charge
    public double calculateFinalPrice() {
        double tax = calculateTax();
        double luxuryCharge = getBasePrice() * 0.05; // 5% luxury charge
        return getBasePrice() + tax + luxuryCharge;
    }// Getters
    public int getNumberOfDoors() {
        return numberOfDoors;
    }
    
    public String getFuelType() {
        return fuelType;
    }
}
