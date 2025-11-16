package flyweight;

import java.util.HashMap;
import java.util.Map;

public class CarFactory {

    private static final Map<String, Car> cars = new HashMap<>();

    public static Car getCar(String model, String color) {
        String key = model + "-" + color;
        if (!cars.containsKey(key)) {
            cars.put(key, new CarModel(model, color));
        }
        return cars.get(key);
    }
}
