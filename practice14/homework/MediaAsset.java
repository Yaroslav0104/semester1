package semester1.practice14.homework;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

abstract class MediaAsset {
    private final String assetId;
    private final String title;
    private final double sizeMb;

    protected MediaAsset(String assetId, String title, double sizeMb) {
        this.assetId = assetId;
        this.title = title;
        this.sizeMb = sizeMb;
    }

    public String getAssetId() {
        return assetId;
    }

    public String getTitle() {
        return title;
    }

    public double getSizeMb() {
        return sizeMb;
    }

    public abstract String getMediaType();

    public abstract String getPlaybackInfo();
}

class VideoClip extends MediaAsset {
    private final String resolution;
    private final int durationSec;

    public VideoClip(String assetId, String title, double sizeMb, String resolution, int durationSec) {
        super(assetId, title, sizeMb);
        this.resolution = resolution;
        this.durationSec = durationSec;
    }

    public String getResolution() {
        return resolution;
    }

    public int getDurationSec() {
        return durationSec;
    }

    @Override
    public String getMediaType() {
        return "VIDEO";
    }

    @Override
    public String getPlaybackInfo() {
        return "Якість: " + resolution + ", " + durationSec + " сек";
    }
}

class AudioTrack extends MediaAsset {
    private final int bitrateKbps;
    private final String artist;

    public AudioTrack(String assetId, String title, double sizeMb, int bitrateKbps, String artist) {
        super(assetId, title, sizeMb);
        this.bitrateKbps = bitrateKbps;
        this.artist = artist;
    }

    public int getBitrateKbps() {
        return bitrateKbps;
    }

    public String getArtist() {
        return artist;
    }

    @Override
    public String getMediaType() {
        return "AUDIO";
    }

    @Override
    public String getPlaybackInfo() {
        return "Виконавець: " + artist + ", " + bitrateKbps + " kbps";
    }
}

class LruCache<K, V> extends LinkedHashMap<K, V> {
    private final int maxCapacity;
    private int hits = 0;
    private int misses = 0;
    private int evictions = 0;

    public LruCache(int maxCapacity) {
        super(maxCapacity, 0.75f, true);
        if (maxCapacity <= 0) {
            throw new IllegalArgumentException("maxCapacity must be > 0");
        }
        this.maxCapacity = maxCapacity;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public int getHits() {
        return hits;
    }

    public int getMisses() {
        return misses;
    }

    public int getEvictions() {
        return evictions;
    }

    public double getHitRate() {
        int total = hits + misses;
        if (total == 0) {
            return 0.0;
        }
        return (hits * 100.0) / total;
    }

    public V fetch(K key) {
        V value = super.get(key);
        if (value != null) {
            hits++;
        } else {
            misses++;
        }
        return value;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        if (size() > maxCapacity) {
            evictions++;
            String info = (eldest.getValue() instanceof MediaAsset ma)
                    ? ma.getTitle()
                    : String.valueOf(eldest.getValue());
            System.out.println("  ♻️ [EVICT #" + evictions + "] Кеш переповнено (> " + maxCapacity
                    + ")! Витіснено найдавніший елемент: " + eldest.getKey() + " (" + info + ")");
            return true;
        }
        return false;
    }
}
