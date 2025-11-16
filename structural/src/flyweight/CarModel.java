package flyweight;

public class CarModel implements Car{
    private String model;
    private String color;

    public CarModel(String model, String color) {
        this.model = model;
        this.color = color;
    }

    @Override
    public void book(String customer, String pickup, String drop) {
        System.out.println("Booking car for " + customer + " from " + pickup + " to " + drop + ". Model: " + model + ", Color: " + color);
    }
}
