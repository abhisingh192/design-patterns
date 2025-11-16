package template;

public class WordDocument extends DocumentGenerator {
    @Override
    protected void open() {
        System.out.println("Opening Word document...");
    }

    @Override
    protected void writeContent() {
        System.out.println("Writing content to Word document...");
    }

    @Override
    protected void save() {
        System.out.println("Saving Word document...");
    }
}
