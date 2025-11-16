package template;

public abstract class DocumentGenerator {
    // Template method (final so subclasses can't override structure)
    public final void generateDocument() {
        open();
        writeContent();
        save();
    }

    protected abstract void open();
    protected abstract void writeContent();
    protected abstract void save();

}
