// Base class
class Course {
    String courseName;
    int duration; // in weeks
// Constructor
    Course(String courseName, int duration) {
    this.courseName = courseName;
    this.duration = duration;
    }
// Display course info
    void displayInfo() {
    System.out.println("Course Name: " + courseName);
    System.out.println("Duration: " + duration + " weeks");
    }
}
// First-level subclass
class OnlineCourse extends Course {
String platform;
boolean isRecorded;
// Constructor
    OnlineCourse(String courseName, int duration, String platform, boolean isRecorded) {
        super(courseName, duration); // Call Course constructor
        this.platform = platform;
        this.isRecorded = isRecorded;
    }
// Override displayInfo to add online details
    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Platform: " + platform);
        System.out.println("Recorded: " + (isRecorded ? "Yes" : "No"));
    }
}
// Second-level subclass
class PaidOnlineCourse extends OnlineCourse {
    double fee;
    double discount; 
// Constructor
    PaidOnlineCourse(String courseName, int duration, String platform, boolean isRecorded, double fee, double discount) {
        super(courseName, duration, platform, isRecorded); // Call OnlineCourse constructor
        this.fee = fee;
        this.discount = discount;
    }
// Override displayInfo to add fee details
    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Course Fee: $" + fee);
        System.out.println("Discount: " + discount + "%");
        System.out.println("Final Price: $" + calculateFinalPrice());
    }
// Method to calculate price after discount
    double calculateFinalPrice() {
        return fee - (fee * discount / 100);
    }
}

// Main class
public class CourseSystem {
    public static void main(String[] args) {
        // Create PaidOnlineCourse object
        PaidOnlineCourse course = new PaidOnlineCourse(
            "Java Programming", 
            6, 
            "Udemy", 
            true, 
            199.99, 
            20.0
        );
// Display course details
        course.displayInfo();
    }
}