class Shape {
    void calculateArea() {
        System.out.println("Calculating area");
    }
}
class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }
    @Override
    void calculateArea() {
        System.out.println("Circle Area: " + (3.14 * radius * radius));
    }
}
class Rectangle extends Shape {
    double length, breadth;
    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }
    @Override
    void calculateArea() {
        System.out.println("Rectangle Area: " + (length * breadth));
    }
}
class Triangle extends Shape {
    double base, height;
    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }
    @Override
    void calculateArea() {
        System.out.println("Triangle Area: " + (0.5 * base * height));
    }
}
public class shape {
    public static void main(String[] args) {
        Shape s;
        s = new Circle(7);
        s.calculateArea();
        s = new Rectangle(10, 5);
        s.calculateArea();
        s = new Triangle(8, 6);
        s.calculateArea();
    }
}

