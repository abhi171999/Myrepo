package Interview;

public class Oops {

    public static void main(String[] args) {
        // Polymorphism: parent reference, child object
        Vehicle vehicle = new Car("BMW");
        Car car = new Car("BMW");

        vehicle.drive(); // Car's drive()
        car.drive(30); // Car's drive(method overloading)
        vehicle.stop(); // Vehicle's stop()

        // Interface reference
        Engine engine = new Car("AUDI");

        engine.start();


    }
}