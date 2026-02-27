package umg.edu.gt.handler;

public class Song {
    private final String title;
    private final String artist;
    private final int durationSeconds; // 5 a 30
    private final int priority;        // 1 = alta, 2 = normal

    public Song(String title, String artist, int durationSeconds, int priority) {
        if (durationSeconds < 5 || durationSeconds > 30) {
            throw new IllegalArgumentException("durationSeconds must be between 5 and 30.");
        }
        if (priority != 1 && priority != 2) {
            throw new IllegalArgumentException("priority must be 1 (high) or 2 (normal).");
        }
        this.title = title;
        this.artist = artist;
        this.durationSeconds = durationSeconds;
        this.priority = priority;
    }

    public String getTitle() { return title; }
    public String getArtist() { return artist; }
    public int getDurationSeconds() { return durationSeconds; }
    public int getPriority() { return priority; }

    @Override
    public String toString() {
        return title + " - " + artist + " (" + durationSeconds + "s)";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Song)) return false;
        Song other = (Song) o;
        // Consideramos duplicada si coincide título+artista
        return safeEq(this.title, other.title) && safeEq(this.artist, other.artist);
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + (title == null ? 0 : title.hashCode());
        result = 31 * result + (artist == null ? 0 : artist.hashCode());
        return result;
    }

    private static boolean safeEq(String a, String b) {
        return a == null ? b == null : a.equals(b);
    }
}
