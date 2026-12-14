package semester1.practice09;

public class Playlist {
    private final String name;
    private final AudioTrack[] tracks;
    private int trackCount;

    public Playlist(String name, int maxTracks) {
        this.name = name;
        this.tracks = new AudioTrack[maxTracks];
        this.trackCount = 0;
    }

    public void addTrack(AudioTrack track) {
        if (track != null && trackCount < tracks.length) tracks[trackCount++] = track;
    }

    public int getTotalDurationSeconds() {
        int total = 0;
        for (int i = 0; i < trackCount; i++) total += tracks[i].getDurationSeconds();
        return total;
    }

    @Override
    public String toString() {
        int total = getTotalDurationSeconds();
        StringBuilder sb = new StringBuilder("Playlist '" + name + "' (" + (total / 60) + " хв " + (total % 60) + " сек):\n");
        for (int i = 0; i < trackCount; i++) sb.append("  ").append(i + 1).append(". ").append(tracks[i]).append("\n");
        return sb.toString().trim();
    }
}
