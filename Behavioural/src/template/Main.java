package template;

public class Main {
    public static void main(String[] args) {
        DocumentGenerator wordDoc = new WordDocument();
        wordDoc.generateDocument();

        System.out.println();

        DocumentGenerator pdfDoc = new PdfDocument();
        pdfDoc.generateDocument();
    }
}
