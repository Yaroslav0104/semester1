package semester1.practice12;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

public class Playlist implements Iterable<Song> {
    private final Set<Song> tracks = new LinkedHashSet<>();

    public Playlist() {
    }

    public Playlist(Set<Song> initialTracks) {
        if (initialTracks != null) {
            tracks.addAll(initialTracks);
        }
    }

    public boolean addSong(Song song) {
        return tracks.add(song);
    }

    public Set<Song> getTracksCopy() {
        return new LinkedHashSet<>(tracks);
    }

    @Override
    public Iterator<Song> iterator() {
        return Collections.unmodifiableSet(new LinkedHashSet<>(tracks)).iterator();
    }
}
