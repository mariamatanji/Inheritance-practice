// Base class
public class Vehicle {
    String brand;
    int speed;

    // Constructor
  public Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    // Method to display vehicle details
    void displayInfo() {
        System.out.println("Brand: " + brand + ", Speed: " + speed + " km/h");
    }
}

// Subclass Car
class Car extends Vehicle {
    int numberOfDoors;

    // Constructor
    Car(String brand, int speed, int numberOfDoors) {
        super(brand, speed); // Call the constructor of the parent class
        this.numberOfDoors = numberOfDoors;
    }

    // Method specific to Car
    void displayCarInfo() {
        displayInfo(); // Call method from parent class
        System.out.println("Number of Doors: " + numberOfDoors);
    }
}

// Subclass Bike
class Bike extends Vehicle {
    boolean hasCarrier;

    // Constructor
    Bike(String brand, int speed, boolean hasCarrier) {
        super(brand, speed); // Call the constructor of the parent class
        this.hasCarrier = hasCarrier;
    }

    // Method specific to Bike
    void displayBikeInfo() {
        displayInfo(); // Call method from parent class
        System.out.println("Has Carrier: " + hasCarrier);
    }
}

// Main class to test the inheritance
public class Main {
    public static void main(String[] args) {
        Car myCar = new Car("Toyota", 180, 4);
        myCar.displayCarInfo();

        Bike myBike = new Bike("Yamaha", 120, true);
        myBike.displayBikeInfo();
    }
}
