package LibPackage;

// Abstract class (Abstraction)
abstract class Person {
    protected int id;
    protected String name;

    public abstract void displayInfo(); // Abstract method
}

public class Student extends Person {
    private String course;

    // Constructor
    public Student(int id, String name, String course) {
        this.id = id;
        this.name = name;
        this.course = course;
    }

    // Getters and Setters (Encapsulation)
    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    // Method overriding (Inheritance)
    @Override
    public void displayInfo() {
        System.out.println("Student ID: " + id + " | Name: " + name + " | Course: " + course);
    }
}
