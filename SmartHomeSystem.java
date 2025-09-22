class Device {
    String deviceId;
    String status;  
Device(String deviceId, String status) {
        this.deviceId = deviceId;
        this.status = status;
    }
// Method to display basic device status
    void displayStatus() {
        System.out.println("Device ID: " + deviceId);
        System.out.println("Status: " + status);
    }
}
// Subclass
class Thermostat extends Device {
    double temperatureSetting;
// Constructor
    Thermostat(String deviceId, String status, double temperatureSetting) {
        super(deviceId, status);  // Call Device constructor
        this.temperatureSetting = temperatureSetting;
    }

// Override displayStatus to include temperature
    @Override
    void displayStatus() {
        super.displayStatus();  
        System.out.println("Temperature Setting: " + temperatureSetting + "°C");
    }
}
// Main class
public class SmartHomeSystem {
public static void main(String[] args) {
 // Create a Thermostat device
        Thermostat thermostat1 = new Thermostat("T1001", "ON", 22.5);
// Display its status
 thermostat1.displayStatus();
    }
}
