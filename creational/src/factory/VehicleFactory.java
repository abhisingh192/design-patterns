package factory;

import java.util.Objects;

public class VehicleFactory {

    public Vehicle createVehicle(String type) {

        if (Objects.equals(type, "car"))
            return new Car();
        else if (Objects.equals(type, "bus"))
            return new Bus();
        else
            throw new IllegalArgumentException("Unknown vehicle type: " + type);
    }
}
