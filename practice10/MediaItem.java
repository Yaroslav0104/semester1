package semester1.practice10;

abstract class MediaItem {
    private final String title;
    private final double sizeMb;

    public MediaItem(String title, double sizeMb) {
        this.title = title;
        this.sizeMb = sizeMb;
    }

    public double getSizeMb() { return sizeMb; }
}
class VideoFile extends MediaItem {
    private final int resolutionHeight;
    private final int durationSec;

    public VideoFile(String title, double sizeMb, int resolutionHeight, int durationSec) {
        super(title, sizeMb);
        this.resolutionHeight = resolutionHeight;
        this.durationSec = durationSec;
    }

    public boolean is4K() { return resolutionHeight >= 2160; }
}

class AudioFile extends MediaItem {
    private final int bitrateKbps;

    public AudioFile(String title, double sizeMb, int bitrateKbps) {
        super(title, sizeMb);
        this.bitrateKbps = bitrateKbps;
    }

    public boolean isLossless() { return bitrateKbps >= 1000; }
}

class EBookFile extends MediaItem {
    private final int pageCount;

    public EBookFile(String title, double sizeMb, int pageCount) {
        super(title, sizeMb);
        this.pageCount = pageCount;
    }
}
