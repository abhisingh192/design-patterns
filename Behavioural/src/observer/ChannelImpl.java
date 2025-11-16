package observer;

import java.util.ArrayList;
import java.util.List;

public class ChannelImpl implements Channel{
    List<Subscriber> subscribers;
    String name;

    public ChannelImpl(String name){
        this.name = name;
        this.subscribers = new ArrayList<>();
    }
    @Override
    public void add(Subscriber s) {
        subscribers.add(s);

    }

    @Override
    public void remove(Subscriber s) {
        subscribers.remove(s);

    }

    @Override
    public void notifySubscribers() {
        for(Subscriber s: subscribers){
             s.update();
        }

    }

    public void uploadVideo(){
        System.out.println("Channel "+name+" has uploaded a new video.");
        notifySubscribers();
    }
}
