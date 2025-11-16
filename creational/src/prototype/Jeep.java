package prototype;

public class Jeep implements Cloneable{
    private String name;
    private String color;

    public String getName() {
        return name;
    }

    public String getColor() {
        return color;
    }

    public Jeep(String name, String color) {
        this.name = name;
        this.color = color;
        }

    public void test() {
        System.out.println("Jeep is being tested");
    }

    @Override
    public Jeep clone() {
        try {
            Jeep clone = (Jeep) super.clone();
            // TODO: copy mutable state here, so the clone can't change the internals of the original
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}
