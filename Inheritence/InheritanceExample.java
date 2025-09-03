package Inheritence;

// Base class (Superclass)
class Vehicle {
    public void startEngine() {
        System.out.println("Engine has started.");
    }
}

// Derived class (Subclass)
class Car extends Vehicle {
    public void drive() {
        System.out.println("The car is moving.");
    }
}

// Main class to test
public class InheritanceExample {
    public static void main(String[] args) {
        Car myCar = new Car();
        myCar.startEngine(); // Inherited from Vehicle
        myCar.drive();       // Defined in Car
    }
}
