package semester1.practice12;

import java.util.Objects;

public final class Song {
    private final String title;
    private final String artist;
    private final int durationSec;

    public Song(String title, String artist, int durationSec) {
        this.title = title;
        this.artist = artist;
        this.durationSec = durationSec;
    }

    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public int getDurationSec() {
        return durationSec;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Song other)) return false;
        return Objects.equals(title, other.title) && Objects.equals(artist, other.artist);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, artist);
    }

    @Override
    public String toString() {
        return artist + " - " + title + " (" + durationSec + "s)";
    }
}
