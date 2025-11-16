package visitor;

public class Main {
    public static void main(String[] args) {

        // visitor me hota hai double dispatch
        Item[] items = new Item[]{
                new Book("1234", 29.99),
                new Book("5678", 39.99),
                new Fruit("Banana", 0.99),
                new Fruit("Apple", 1.29)
        };

        Visitor visitor = new CostVisitor();
        double total = 0;
        for (Item item : items) {
            item.accept(visitor);
            if (item instanceof Book) {
                total += ((Book) item).price;
            } else if (item instanceof Fruit) {
                total += ((Fruit) item).price;
            }
        }
        System.out.println("Total Cost: " + total);
    }
}
