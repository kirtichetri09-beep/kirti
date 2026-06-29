package javaapplication1;

public class JavaApplication1 {

    public static void main(String[] args) {

        Dog d = new Dog();

        d.display();
        d.sound();
    }
}


// Parent Class
class Animal {

    String name = "Animal";

    void display() {
        System.out.println("This is " + name);
    }

    void sound() {
        System.out.println("Animal makes sound");
    }
}


// Child Class (Inheritance)
class Dog extends Animal {

    // Method Overriding
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}