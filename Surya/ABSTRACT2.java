abstract class VEhicle {
    String brand;
    void start() {
        System.out.println("Vehicle started");
    }
    abstract void fuelType();
}
class Car extends VEhicle {
    void fuelType() {
        System.out.println("diesel");
    }
}
class Bike extends VEhicle {
    void fuelType() {
        System.out.println("petrol");
    }
}
public class ABSTRACT2 {
    public static void main(String[] args) {
        Car myCar = new Car();
        myCar.brand = "Tata";
        System.out.println("Car brand: " + myCar.brand);
        myCar.start();
        myCar.fuelType();
        System.out.println();
        Bike myBike = new Bike();
        myBike.brand = "MT-15";
        System.out.println("Bike brand: " + myBike.brand);
        myBike.start();
        myBike.fuelType();
    }
}