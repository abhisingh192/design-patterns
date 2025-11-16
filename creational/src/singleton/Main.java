package singleton;

public class Main {

    public static void main(String[] args) {
        Singleton s = Singleton.getInstance();
        Singleton t = Singleton.getInstance();

        System.out.println( s.hashCode()  );
        System.out.println( t.hashCode()  );
    }


}

