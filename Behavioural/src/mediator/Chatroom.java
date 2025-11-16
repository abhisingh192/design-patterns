package mediator;

import java.nio.file.attribute.UserPrincipal;
import java.util.ArrayList;
import java.util.List;

public class Chatroom implements ChatMediator{

    List<User> users = new ArrayList<>();


    @Override
    public void sendMessage(String message, User user) {
        for (User u : users) {
            // message should not be received by the user sending it
            if (u != user) {
                u.receive(message);
            }
        }
    }

    @Override
    public void addUser(User user) {
        users.add(user);
    }
}
