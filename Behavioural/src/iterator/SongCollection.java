package iterator;

public class SongCollection implements Aggregate<String> {

    private String[] songs;
    private int count = 0;
    private static final int MAX_SONGS = 10;

    public SongCollection() {
        songs = new String[MAX_SONGS];
    }

    public void addSong(String song) {
        if (count < MAX_SONGS) {
            songs[count++] = song;
        } else {
            System.out.println("Song collection is full!");
        }
    }

    @Override
    public Iterator<String> createIterator() {
        return new SongIterator(songs, count);
    }
}
