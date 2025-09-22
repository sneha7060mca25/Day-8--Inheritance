// Superclass
class Person {
    String name;
    int age;
// Constructor
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
// Display common info
    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}
// Subclass 1: Teacher
class Teacher extends Person {
    String subject;

    Teacher(String name, int age, String subject) {
        super(name, age); // Call Person constructor
        this.subject = subject;
    }

    void displayRole() {
        System.out.println("Role: Teacher");
        displayInfo();
        System.out.println("Subject: " + subject);
    }
}
// Subclass 2: Student
class Student extends Person {
    String grade;

    Student(String name, int age, String grade) {
        super(name, age);
        this.grade = grade;
    }

    void displayRole() {
        System.out.println("Role: Student");
        displayInfo();
        System.out.println("Grade: " + grade);
    }
}
// Subclass 3: Staff
class Staff extends Person {
    String department;

    Staff(String name, int age, String department) {
        super(name, age);
        this.department = department;
    }

void displayRole() {
System.out.println("Role: Staff");
displayInfo();
System.out.println("Department: " + department);
    }
}
// Main class to test the hierarchy
public class SchoolSystem {
    public static void main(String[] args) {
// Create objects
Teacher teacher = new Teacher("Mr. John", 40, "Mathematics");
Student student = new Student("Alice", 16, "10th Grade");
Staff staff = new Staff("Mrs. Davis", 35, "Administration");
// Display roles and details
System.out.println("Teacher Info");
teacher.displayRole();
System.out.println("\n Student Info");
student.displayRole();
System.out.println("\n Staff Info");
staff.displayRole();
    }
}