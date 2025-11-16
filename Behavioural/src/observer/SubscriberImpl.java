package observer;

public class SubscriberImpl implements Subscriber{
    String name;
    public SubscriberImpl(String name){
        this.name = name;
    }
    public void update(){
        System.out.println("Subscriber "+name+" has received an update.");
    }
}
