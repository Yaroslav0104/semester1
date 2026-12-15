package semester1.practice14.homework;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class Task3GenericCacheEngine {
    public static void main(String[] args) {
        LruCache<String, MediaAsset> mediaCache = new LruCache<>(3);

        VideoClip vid01 = new VideoClip("VID-01", "Java Generics Lecture", 420.5, "1080p", 2700);
        AudioTrack aud01 = new AudioTrack("AUD-01", "Lo-Fi Coding Beats", 18.4, 320, "SynthWave Studio");
        VideoClip vid02 = new VideoClip("VID-02", "Big-O Visualization", 315.0, "4K", 1450);
        AudioTrack aud02 = new AudioTrack("AUD-02", "Tech Podcast Ep.14", 45.6, 192, "DevTalk UA");
        VideoClip vid03 = new VideoClip("VID-03", "Map Internals Deep Dive", 510.0, "1080p", 3120);

        System.out.println("================ УЗАГАЛЬНЕНИЙ LRU-КЕШ МЕДІАФАЙЛІВ (GENERICS + LINKEDHASHMAP) ================");
        System.out.println("[1. ПОЧАТКОВЕ НАПОВНЕННЯ КЕШУ (maxCapacity = 3, accessOrder = true)]:");
        mediaCache.put(vid01.getAssetId(), vid01);
        mediaCache.put(aud01.getAssetId(), aud01);
        mediaCache.put(vid02.getAssetId(), vid02);
        System.out.println("  + Додано VID-01, AUD-01, VID-02");
        System.out.println("  Порядок ключів (від найстарішого LRU до найсвіжішого MRU): " + new ArrayList<>(mediaCache.keySet()));

        System.out.println("\n[2. ЗВЕРНЕННЯ ДО КЕШУ ТА АВТОМАТИЧНЕ LRU-ВИТІСНЕННЯ]:");
        MediaAsset hit1 = mediaCache.fetch("VID-01");
        VideoClip vc1 = (VideoClip) hit1;
        System.out.println("  ✅ [HIT]  fetch('VID-01') -> [" + vc1.getMediaType() + "] " + vc1.getTitle()
                + " (" + vc1.getResolution() + ", " + vc1.getDurationSec() + " сек, " + vc1.getSizeMb() + " МБ)");
        System.out.println("     Новий порядок (VID-01 перемістився в MRU): " + new ArrayList<>(mediaCache.keySet()));

        MediaAsset miss1 = mediaCache.fetch("UNKNOWN");
        System.out.println("  ❌ [MISS] fetch('UNKNOWN') -> " + miss1 + " (файл відсутній у кеші)");

        System.out.println("  + Додавання AUD-02 ('Tech Podcast Ep.14')...");
        mediaCache.put(aud02.getAssetId(), aud02);
        System.out.println("     Новий порядок: " + new ArrayList<>(mediaCache.keySet()));

        MediaAsset hit2 = mediaCache.fetch("VID-02");
        VideoClip vc2 = (VideoClip) hit2;
        System.out.println("  ✅ [HIT]  fetch('VID-02') -> [" + vc2.getMediaType() + "] " + vc2.getTitle()
                + " (" + vc2.getResolution() + ", " + vc2.getDurationSec() + " сек, " + vc2.getSizeMb() + " МБ)");
        System.out.println("     Новий порядок (VID-02 перемістився в MRU): " + new ArrayList<>(mediaCache.keySet()));

        System.out.println("  + Додавання VID-03 ('Map Internals Deep Dive')...");
        mediaCache.put(vid03.getAssetId(), vid03);
        System.out.println("     Новий порядок: " + new ArrayList<>(mediaCache.keySet()));

        System.out.println("\n[3. ФІНАЛЬНИЙ СТАН КЕШУ ТА ПОЛІМОРФНИЙ ЗВІТ]:");
        var entries = new ArrayList<>(mediaCache.entrySet());
        double totalSizeMb = 0.0;
        for (int i = 0; i < entries.size(); i++) {
            MediaAsset asset = entries.get(i).getValue();
            totalSizeMb += asset.getSizeMb();
            String typeLabel = String.format("%-5s", asset.getMediaType());
            String titleLabel = String.format("%-23s", asset.getTitle());
            String infoLabel = String.format("%-33s", asset.getPlaybackInfo());
            System.out.println("  " + (i + 1) + ". [" + typeLabel + "] " + asset.getAssetId()
                    + " | " + titleLabel + " | " + infoLabel + " | " + asset.getSizeMb() + " МБ");
        }
        String formattedSize = String.format(Locale.US, "%.1f", totalSizeMb);
        String formattedHitRate = String.format(Locale.US, "%.2f", mediaCache.getHitRate());
        System.out.println("  Загальний обсяг активного кешу: " + formattedSize + " МБ ("
                + mediaCache.size() + " / " + mediaCache.getMaxCapacity() + " слотів)");
        System.out.println("  Метрики продуктивності: Hits = " + mediaCache.getHits()
                + " | Misses = " + mediaCache.getMisses()
                + " | Hit Rate = " + formattedHitRate + "%"
                + " | Evictions = " + mediaCache.getEvictions());
        System.out.println("=============================================================================================");
    }
}
