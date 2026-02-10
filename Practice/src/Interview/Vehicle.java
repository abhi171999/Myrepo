package Interview;

// Abstraction using interface
interface Engine{

    void start(); //abstract method
}

// Abstraction using abstract class
abstract class Vehicle {

    // Encapsulation
    private String brand;

    public Vehicle(String brand) {
        this.brand = brand;
    }

    // Encapsulation: getter
    public String getBrand(){
        return brand;
    }

    // Abstract method (Abstraction)
    abstract void drive();

    // Concrete method
    void stop(){
        System.out.println("Vehicle stopped");
    }

}
// Inheritance + Interface implementation
class Car extends Vehicle implements Engine{

    public Car(String brand){
        super(brand);
    }

    // Polymorphism (method overloading)
    public void drive(int speed){
        System.out.println("Car is driving at a speed of  " + speed);
    }

    // Polymorphism (method overriding)
    @Override
    public void drive(){
        System.out.println(getBrand() + " car is driving");
    }

    @Override
    public void start(){
        System.out.println(getBrand() + " engine started");
    }
}

