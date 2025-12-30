public class Main {

    public static void main(String[] args) {

        Driver driver1 = new Driver("Alex");
        Driver driver2 = new Driver("John");

        Vehicle car = new Car("Toyota", 2020, driver1);
        Vehicle motorcycle = new Motorcycle("Yamaha", 2018, driver2);
        Vehicle truck = new Truck("Volvo", 2015, driver1);

        Vehicle[] vehicles = {car, motorcycle, truck};

        for (Vehicle v : vehicles) {
            v.startEngine();
            v.displayInfo();
            v.driver.displayDriverInfo();
            v.stopEngine();
            System.out.println("-------------");
        }
    }
}
