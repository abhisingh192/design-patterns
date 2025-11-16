package memento;

import java.util.Stack;

public class History {
    // this is the caretaker class that manages the mementos

    private final Stack<TextMemento> history = new Stack<>();

    public void push(TextMemento memento) {
        history.push(memento);
    }

    public TextMemento pop() {
        if (!history.isEmpty()) {
            return history.pop();
        }
        return null;
    }
}
