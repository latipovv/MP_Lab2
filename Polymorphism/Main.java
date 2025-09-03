package Polymorphism;

// Base class
abstract class Shape {
    abstract double getArea(); // abstract method (like pure virtual in C++)
}

// Rectangle class
class Rectangle extends Shape {
    double w, h;

    Rectangle(double width, double height) {
        this.w = width;
        this.h = height;
    }

    @Override
    double getArea() {
        return w * h;
    }
}

// Circle class
class Circle extends Shape {
    double r;

    Circle(double radius) {
        this.r = radius;
    }

    @Override
    double getArea() {
        return Math.PI * r * r;
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        Shape[] shapes = {
                new Rectangle(10, 5),
                new Circle(3)
        };

        for (Shape shape : shapes) {
            System.out.println("Area: " + shape.getArea());
        }
    }
}
