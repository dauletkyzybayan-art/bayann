public class Motorcycle extends Vehicle {

    public Motorcycle(String brand, int year, Driver driver) {
        super(brand, year, driver);
    }

    @Override
    public void startEngine() {
        System.out.println("Motorcycle engine started");
    }

    @Override
    public void stopEngine() {
        System.out.println("Motorcycle engine stopped");
    }
}
