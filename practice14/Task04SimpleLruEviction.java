package semester1.practice14;

import java.util.LinkedHashMap;
import java.util.Map;

public class Task04SimpleLruEviction {
    public static void main(String[] args) {
        Map<Integer, String> lru = new LinkedHashMap<>(4, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<Integer, String> eldest) {
                return size() > 3;
            }
        };

        lru.put(1, "One");
        lru.put(2, "Two");
        lru.put(3, "Three");
        lru.get(1);
        lru.put(4, "Four");

        System.out.println("Стан LRU-кешу після додавання 4 (витіснено ключ 2): " + lru);
    }
}
