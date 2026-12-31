
import java.util.Scanner;
class Shape {
    double area;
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
        area = 3.14 * radius * radius;
        System.out.println("Circle Area: " + area);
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
        area = length * breadth;
        System.out.println("Rectangle Area: " + area);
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
        area = 0.5 * base * height;
        System.out.println("Triangle Area: " + area);
    }
}
public class shape_max {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter circle radius: ");
        double r = sc.nextDouble();
        System.out.print("Enter rectangle length: ");
        double l = sc.nextDouble();
        System.out.print("Enter rectangle breadth: ");
        double b = sc.nextDouble();
        System.out.print("Enter triangle base: ");
        double base = sc.nextDouble();
        System.out.print("Enter triangle height: ");
        double h = sc.nextDouble();
        Circle c = new Circle(r);
        Rectangle rect = new Rectangle(l, b);
        Triangle t = new Triangle(base, h);
        System.out.println("\n--- Area Calculation ---");
        c.calculateArea();
        rect.calculateArea();
        t.calculateArea();
        double maxArea = c.area;
        String maxShape = "Circle";
        if (rect.area > maxArea) {
            maxArea = rect.area;
            maxShape = "Rectangle";
        }
        if (t.area > maxArea) {
            maxArea = t.area;
            maxShape = "Triangle";
        }
        System.out.println("\n--- Maximum Area ---");
        System.out.println("Max_Area: " + maxArea);
        System.out.println("Shape: " + maxShape);
        sc.close();
    }
}
