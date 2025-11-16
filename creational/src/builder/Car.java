package builder;

public class Car {

    String brand;
    String type;
    String model;
    int price;
    String color;
    String engine;

    public Car(CarBuilder carBuilder) {
        this.brand = carBuilder.brand;
        this.type = carBuilder.type;
        this.model = carBuilder.model;
        this.price = carBuilder.price;
        this.color = carBuilder.color;
        this.engine = carBuilder.engine;
    }

    // now if i want to create a new object of car, I need to give the params in the correct order
    // this is a bit tedious, so we use the builder pattern


    public String getBrand() {
        return brand;
    }

    public String getType() {
        return type;
    }

    public String getModel() {
        return model;
    }

    public int getPrice() {
        return price;
    }

    public String getColor() {
        return color;
    }

    public String getEngine() {
        return engine;
    }


    static class CarBuilder {
        String brand;
        String type;
        String model;
        int price;
        String color;
        String engine;

        public CarBuilder() {}

        public CarBuilder setBrand(String brand) {
            this.brand = brand;
            return this;
        }

        public CarBuilder setType(String type) {
            this.type = type;
            return this;
        }

        public CarBuilder setModel(String model) {
            this.model = model;
            return this;
        }

        public CarBuilder setPrice(int price) {
            this.price = price;
            return this;
        }

        public CarBuilder setColor(String color) {
            this.color = color;
            return this;
        }

        public CarBuilder setEngine(String engine) {
            this.engine = engine;
            return this;
        }
        
        public Car build() {
            return new Car(this);
        }
    }
}
