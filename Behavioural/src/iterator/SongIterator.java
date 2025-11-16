package iterator;

public class SongIterator implements Iterator<String> {
    private String[] songs;
    private int position = 0;
    private int count;

    public SongIterator(String[] songs, int count) {
        this.songs = songs;
        this.count = count;
    }

    @Override
    public boolean hasNext() {
        return position < count && songs[position] != null;
    }

    @Override
    public String next() {
        return songs[position++];
    }
}
