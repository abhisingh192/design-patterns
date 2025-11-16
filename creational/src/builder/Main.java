package builder;

public class Main {
    public static void main(String[] args) {

        Car car = new Car.CarBuilder()
                .setBrand("Toyota")
                .setType("SUV")
                .setModel("RAV4")
                .setPrice(30000)
                .setColor("Red")
                .setEngine("Hybrid")
                .build();

        System.out.println(car);
    }
}
