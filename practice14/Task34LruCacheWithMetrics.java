package semester1.practice14;

import java.util.LinkedHashMap;
import java.util.Map;

public class Task34LruCacheWithMetrics {
    static class SimpleLruCache<K, V> extends LinkedHashMap<K, V> {
        private final int maxCapacity;
        private int hits = 0;
        private int misses = 0;

        public SimpleLruCache(int maxCapacity) {
            super(maxCapacity, 0.75f, true);
            this.maxCapacity = maxCapacity;
        }

        public V fetch(K key) {
            V val = super.get(key);
            if (val != null) {
                hits++;
            } else {
                misses++;
            }
            return val;
        }

        public double getHitRate() {
            int total = hits + misses;
            return total == 0 ? 0.0 : (hits * 100.0) / total;
        }

        @Override
        protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
            return size() > maxCapacity;
        }
    }

    public static void main(String[] args) {
        SimpleLruCache<String, String> cache = new SimpleLruCache<>(3);
        cache.put("k1", "v1");
        cache.put("k2", "v2");
        cache.put("k3", "v3");

        cache.fetch("k1");
        cache.fetch("k4");
        cache.put("k4", "v4");
        cache.fetch("k2");
        cache.fetch("k4");
        cache.fetch("missing");

        System.out.printf("Cache Hit Rate: %.2f%%, стан кешу: %s%n", cache.getHitRate(), cache);
    }
}
