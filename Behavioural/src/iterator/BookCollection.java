package iterator;

import java.util.ArrayList;
import java.util.List;

public class BookCollection implements Aggregate<String>{

    private List<String> books = new ArrayList<>();

    public void addBook(String book) {
        books.add(book);
    }

    public Iterator<String> createBookIterator() {
        return new BookIterator(books);
    }


    @Override
    public Iterator<String> createIterator() {
        return new BookIterator(books);
    }
}
