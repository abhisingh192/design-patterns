package visitor;

public class CostVisitor implements Visitor{
    @Override
    public void visit(Book book) {
        System.out.println( "Book: " + book.name + ", ISBN: " + book.isbn + ", Price: " + book.price);
    }

    @Override
    public void visit(Fruit fruit) {
        System.out.println( "Fruit: " + fruit.name + ", Price: " + fruit.price);
    }
}
