class Vehicle {
    public void start() {
        System.out.println("Vehicle sound system starting...");
    }
}

class Bike extends Vehicle {
    @Override
    public void start() {
        System.out.println("Bike: vroom vroom sound");
    }
}
class Car extends Vehicle {
    @Override
    public void start() {
        System.out.println("Car: room roam sound");
    }
}
class Bus extends Vehicle {
    @Override
    public void start() {
        System.out.println("Bus: loud engine roar and horn sound");
    }
}
public class Vehicle_override {
    public static void main(String[] args) {
        Vehicle bike = new Bike();
        Vehicle car = new Car();
        Vehicle bus = new Bus();
        bike.start();
        car.start(); 
        bus.start(); 
    }
}

