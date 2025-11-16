package mediator;

public class Main {

    public static void main(String[] args) {

        ChatMediator mediator = new Chatroom();

        User user1 = new ChatUser(mediator, "Alice");
        User user2 = new ChatUser(mediator, "Bob");
        User user3 = new ChatUser(mediator, "Charlie");
        User user4 = new ChatUser(mediator, "Diana");

        mediator.addUser(user1);
        mediator.addUser(user2);
        mediator.addUser(user3);
        mediator.addUser(user4);

        user1.send("Hello, everyone!");
//        user2.send("Hi Alice!");
    }
}
