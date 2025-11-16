package memento;

public class Main {

    public static void main(String[] args) {

        TextEditor textEditor = new TextEditor();
        History history = new History();

        textEditor.setText("Version 1");
        history.push(textEditor.save());

        textEditor.setText("Version 2");
        history.push(textEditor.save());


        textEditor.setText("Version 3");
        System.out.println("Current Text: " + textEditor.getText());

        textEditor.restore(history.pop());
        System.out.println("After Undo: " + textEditor.getText());
    }
}
