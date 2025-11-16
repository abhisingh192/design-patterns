package prototype;

public class Main {

    public static void main(String[] args) {

        Jeep j1 = new Jeep("Jeep1", "Red");
        j1.test();

        Jeep j2 = j1.clone();
        System.out.println(j2.getColor());
        j2.test();
    }
}
