package memento;

public class TextMemento {

    // this is the memento class that stores the state of the TextEditor

    private final String text;

    public TextMemento(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

}
