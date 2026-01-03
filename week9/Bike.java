package week9;


/**
 * Write a description of class bike here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
// Bike class extending Vehicle
public class Bike extends Vehicle {
    // Additional attributes
    private String bikeType; // e.g., "Sport", "Cruiser", "Standard"
    private int engineCapacity; // in cc
    
    // Constructor
    public Bike(int vehicleId, String brand, double basePrice,
                String bikeType, int engineCapacity) {
        super(vehicleId, brand, basePrice);
        this.bikeType = bikeType;
        this.engineCapacity = engineCapacity;
    }// Overriding displayVehicleInfo to include Bike-specific details
    @Override
    public void displayVehicleInfo() {
        super.displayVehicleInfo();
        System.out.println("Bike Type: " + bikeType);
        System.out.println("Engine Capacity: " + engineCapacity + " cc");
    }
    
    // Method to calculate final price (base price + tax, no luxury charge)
    public double calculateFinalPrice() {
        double tax = calculateTax();
        return getBasePrice() + tax;
    } // Getters
    public String getBikeType() {
        return bikeType;
    }
    
    public int getEngineCapacity() {
        return engineCapacity;
    }
}