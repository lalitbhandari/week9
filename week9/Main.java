package week9;


/**
 * Write a description of class main here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Main {
    public static void main(String[] args) {
        // Create a Car object
        Car car = new Car(101, "Toyota", 30000.0, 4, "Petrol");
        System.out.println("=== CAR DETAILS ===");
        car.displayVehicleInfo();
        System.out.println("Tax: $" + car.calculateTax());
        System.out.println("Final Price: $" + car.calculateFinalPrice());
        
        System.out.println("\n=== BIKE DETAILS ===");
        // Create a Bike object
        Bike bike = new Bike(202, "Yamaha", 5000.0, "Sport", 600);
        bike.displayVehicleInfo();
        System.out.println("Tax: $" + bike.calculateTax());
        System.out.println("Final Price: $" + bike.calculateFinalPrice());
    }
}