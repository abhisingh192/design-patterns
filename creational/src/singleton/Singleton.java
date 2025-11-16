package singleton;

public class Singleton {
    // default value in null if we do not give, if we dont make it static, we cant use it in static method. a
    // and we also need private, otherwise people can use it outside the class also
     static Singleton instance;

    private Singleton(){};

    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }

}
