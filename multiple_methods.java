
public class multiple_methods {
    static double calculateArea(double radius) {
        return 3.14 * radius * radius;
    }
    static int calculateArea(int length, int breadth) {
        return length * breadth;
    }
    static int calculateArea(int side) {
        return side * side;
    }
    public static void main(String[] args) {
        System.out.println("Circle Area: " + calculateArea(5.0));
        System.out.println("Rectangle Area: " + calculateArea(10, 5));
        System.out.println("Square Area: " + calculateArea(4));
    }
}

