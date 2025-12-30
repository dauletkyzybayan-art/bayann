public class Car extends Vehicle {

    public Car(String brand, int year, Driver driver) {
        super(brand, year, driver);
    }

    @Override
    public void startEngine() {
        System.out.println("Car engine started");
    }

    @Override
    public void stopEngine() {
        System.out.println("Car engine stopped");
    }
}
