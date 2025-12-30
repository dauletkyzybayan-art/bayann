public class Truck extends Vehicle {

    public Truck(String brand, int year, Driver driver) {
        super(brand, year, driver);
    }

    @Override
    public void startEngine() {
        System.out.println("Truck engine started");
    }

    @Override
    public void stopEngine() {
        System.out.println("Truck engine stopped");
    }
}
