package visitor;

public class Book implements Item{

    String name;
    String isbn;

    double price;

    public Book(String isbn, double price) {
        this.isbn = isbn;
        this.price = price;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
