package org.delete;



public class Student {
    String name;
    int age;
    int id;

    // Constructor 1: Default constructor
    public Student() {
        this.name = "Unknown";
        this.age = 0;
        this.id = 0;
    }

    // Constructor 2: Overloaded with name and id
    public Student(String name, int id) {
        this.name = name;
        this.id = id;
        this.age = 0; // default age
    }

    // Constructor 3: Overloaded with all three parameters
    public Student(String name, int age, int id) {
        this.name = name;
        this.age = age;
        this.id = id;
    }

    public void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age + ", ID: " + id);
    }

    public static void main(String[] args) {
        Student s1 = new Student(); // Calls Constructor 1
        Student s2 = new Student("Alice", 101); // Calls Constructor 2
        Student s3 = new Student("Bob", 20, 102); // Calls Constructor 3

        s1.displayInfo(); // Output: Name: Unknown, Age: 0, ID: 0
        s2.displayInfo(); // Output: Name: Alice, Age: 0, ID: 101
        s3.displayInfo(); // Output: Name: Bob, Age: 20, ID: 102
    }
}
