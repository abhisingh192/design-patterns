package iterator;

import java.util.List;

public class BookIterator implements Iterator<String> {

    private final List<String> books;
    private int position = 0;

    public BookIterator(List<String> books) {
        this.books = books;
    }

    @Override
    public boolean hasNext() {
        return position < books.size();
    }

    @Override
    public String next() {
        if (!hasNext()) {
            throw new IndexOutOfBoundsException("No more books in the collection.");
        }
        return books.get(position++);
    }
}
