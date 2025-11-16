package factory;

public class Main {
    public static void main(String[] args) {

        VehicleFactory vehicleFactory = new VehicleFactory();
        Vehicle car  = vehicleFactory.createVehicle("car");
        Vehicle bus  = vehicleFactory.createVehicle("bus");

        car.start();
        bus.start();

    }
}
