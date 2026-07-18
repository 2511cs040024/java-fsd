class Vehicle {

    void start() {
        System.out.println("Vehicle is Starting");
    }
}

class Car extends Vehicle {

    @Override
    void start() {
        System.out.println("Car Starts with Push Button");
    }
}

class Bike extends Vehicle {

    @Override
    void start() {
        System.out.println("Bike Starts with Self Start");
    }
}

class Bus extends Vehicle {

    @Override
    void start() {
        System.out.println("Bus Starts with Air Ignition");
    }
}

public class PolymorphicArrayDemo {

    public static void main(String[] args) {

        Vehicle[] vehicles = {
            new Car(),
            new Bike(),
            new Bus()
        };

        System.out.println("Vehicle Operations\n");

        for (Vehicle v : vehicles) {
            v.start();
        }
    }
}