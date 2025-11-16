package iterator;

public class Main {
    public static void main(String[] args) {
        // Book Collection
        BookCollection books = new BookCollection();
        books.addBook("Design Patterns");
        books.addBook("Clean Code");

        // Song Collection
        SongCollection songs = new SongCollection();
        songs.addSong("Imagine");
        songs.addSong("Bohemian Rhapsody");

        // Iterate over both using same interface
        printCollection(books.createIterator());
        printCollection(songs.createIterator());
    }

    private static void printCollection(Iterator<String> iterator) {
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
        System.out.println("----");
    }
}
