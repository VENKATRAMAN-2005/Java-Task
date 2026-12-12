package JavaOopsTest;

public class Shape {
    void calculateArea() {
        System.out.println("Calculate Area");
    }
}
class Rectangle extends Shape {
    void calculateArea() {
        int length = 10, breadth = 5;
        System.out.println("Rectangle Area: " + (length * breadth));
    }
}
class Circle extends Shape {
    void calculateArea() {
        double radius = 5;
        System.out.println("Circle Area: " + (3.14 * radius * radius));
    }
}
