package observer;

public interface Channel {

    void add(Subscriber s);
    void remove(Subscriber s);
    void notifySubscribers();
}
