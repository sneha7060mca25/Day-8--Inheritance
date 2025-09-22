// Superclass
class Vehicle {
    String model;
    int maxSpeed;

    // Constructor
    Vehicle(String model, int maxSpeed) {
        this.model = model;
        this.maxSpeed = maxSpeed;
    }

    // Display vehicle info
    void displayInfo() {
        System.out.println("Model: " + model);
        System.out.println("Max Speed: " + maxSpeed + " km/h");
    }
}

// Interface
interface Refuelable {
    void refuel();  // Abstract method to be implemented by petrol vehicles
}

// Subclass 1: ElectricVehicle
class ElectricVehicle extends Vehicle {

    ElectricVehicle(String model, int maxSpeed) {
        super(model, maxSpeed);
    }

    void charge() {
        System.out.println("Charging electric vehicle...");
    }
}

// Subclass 2: PetrolVehicle
class PetrolVehicle extends Vehicle implements Refuelable {

    PetrolVehicle(String model, int maxSpeed) {
        super(model, maxSpeed);
    }

    // Implement refuel() method from Refuelable interface
    public void refuel() {
        System.out.println("Refueling petrol vehicle...");
    }
}

// Main class to test the system
public class VehicleSystem {
    public static void main(String[] args) {
        // Electric vehicle
        System.out.println("---- Electric Vehicle ----");
        ElectricVehicle ev = new ElectricVehicle("Tesla Model 3", 200);
        ev.displayInfo();
        ev.charge();

        // Petrol vehicle
        System.out.println("\n---- Petrol Vehicle ----");
        PetrolVehicle pv = new PetrolVehicle("Toyota Corolla", 180);
        pv.displayInfo();
        pv.refuel();
    }
}
