package javaapplication2;

class Student {

    int id;
    String name;

    // Default Constructor
    Student() {
        id = 0;
        name = "Kirti";
    }

    // Parameterized Constructor
    Student(int i, String n) {
        id = i;
        name = n;
    }

    // Method Overloading
    void display() {
        System.out.println("ID : " + id);
        System.out.println("Name : " + name);
    }

    void display(String course) {
        System.out.println("ID : " + id);
        System.out.println("Name : " + name);
        System.out.println("Course : " + course);
    }

    // Static Method
    static void college() {
        System.out.println("College : MVLU College");
    }
}

public class JavaApplication2 {

    public static void main(String[] args) {

        Student.college();

        Student s1 = new Student();
        Student s2 = new Student(101, "Vivek");

        System.out.println("\nStudent 1");
        s1.display();

        System.out.println("\nStudent 2");
        s2.display("B.Sc Computer Science");
    }
}