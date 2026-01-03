package week9;
public class Vehicle {
    // Attributes
    private int vehicleId;
    private String brand;
    private double basePrice;
    
    // Constructor
    public Vehicle(int vehicleId, String brand, double basePrice) {
        this.vehicleId = vehicleId;
        this.brand = brand;
        this.basePrice = basePrice;
    }
    
    // Method to display vehicle information
    public void displayVehicleInfo() {
        System.out.println("Vehicle ID: " + vehicleId);
        System.out.println("Brand: " + brand);
        System.out.println("Base Price: $" + basePrice);
    }
    
    // Method to calculate tax (10% of base price)
    public double calculateTax() {
        return basePrice * 0.10;
    }
    
    // Getter methods (useful for child classes)
    public int getVehicleId() {
        return vehicleId;
    }
    
    public String getBrand() {
        return brand;
    }
    
    public double getBasePrice() {
        return basePrice;
    }
    
    // Setter methods (if needed)
    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }
}



