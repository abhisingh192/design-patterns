package observer;

public class Main {
    public static void main(String[] args) {

        ChannelImpl channel = new ChannelImpl("test");
        SubscriberImpl s1 = new SubscriberImpl("s1");
        SubscriberImpl s2 = new SubscriberImpl("s2");
        channel.add(s1);
        channel.add(s2);
        channel.uploadVideo();

    }
}
