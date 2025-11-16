package flyweight;

public class Main {
    public static void main(String[] args) {
        Car car1 = CarFactory.getCar("Sedan", "Red");
        car1.book("Alice", "Location A", "Location B");

        Car car2 = CarFactory.getCar("SUV", "Blue");
        car2.book("Bob", "Location C", "Location D");

        Car car3 = CarFactory.getCar("Sedan", "Red");
        car3.book("Charlie", "Location E", "Location F");

        System.out.println("car1 and car3 are the same instance: " + (car1 == car3));
        System.out.println("car1 and car3 are the same instance: " + (car1 == car2));
    }
}
