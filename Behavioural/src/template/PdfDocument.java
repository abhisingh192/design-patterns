package template;

public class PdfDocument extends DocumentGenerator {
    @Override
    protected void open() {
        System.out.println("Opening PDF document...");
    }

    @Override
    protected void writeContent() {
        System.out.println("Writing content to PDF document...");
    }

    @Override
    protected void save() {
        System.out.println("Saving PDF document...");
    }
}
