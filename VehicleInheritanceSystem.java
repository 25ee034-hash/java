class Vehicle {
    protected String brand;
    protected int speed;
    public Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }
    public void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed);
    }
}
class Car extends Vehicle {
    private int numberOfDoors;
    public Car(String brand, int speed, int numberOfDoors) {
        super(brand, speed);
        this.numberOfDoors = numberOfDoors;
    }
    @Override
    public void displayDetails() {
        System.out.println("Car Details:");
        super.displayDetails();
        System.out.println("Number of Doors: " + numberOfDoors);
    }
}
class Bike extends Vehicle {
    private String bikeType;

    public Bike(String brand, int speed, String bikeType) {
        super(brand, speed);
        this.bikeType = bikeType;
    }
    @Override
    public void displayDetails() {
        System.out.println("Bike Details:");
        super.displayDetails();
        System.out.println("Bike Type: " + bikeType);
    }
}
public class VehicleInheritanceSystem {
    public static void main(String[] args) {
        Vehicle car = new Car("Toyota", 180, 4);
        Vehicle bike = new Bike("Yamaha", 120, "Sports");

        car.displayDetails();
        bike.displayDetails();
    }
}

