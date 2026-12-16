package semester1.practice14;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class Task21GenericFrequencyCounter {
    static class FrequencyCounter<T> {
        private final Map<T, Integer> counts = new HashMap<>();

        public void record(T item) {
            if (item != null) {
                counts.merge(item, 1, Integer::sum);
            }
        }

        public int getCount(T item) {
            return counts.getOrDefault(item, 0);
        }

        public T getMostFrequent() {
            T best = null;
            int max = 0;
            for (Map.Entry<T, Integer> entry : counts.entrySet()) {
                if (entry.getValue() > max) {
                    max = entry.getValue();
                    best = entry.getKey();
                }
            }
            return best;
        }

        public static <E extends Comparable<E>> TreeMap<E, Integer> toSortedMap(FrequencyCounter<E> counter) {
            return new TreeMap<>(counter.counts);
        }
    }

    public static void main(String[] args) {
        FrequencyCounter<String> words = new FrequencyCounter<>();
        for (String w : new String[]{"java", "code", "java", "map", "java", "code"}) {
            words.record(w);
        }
        System.out.println("Найчастіше слово: " + words.getMostFrequent() + " (" + words.getCount("java") + ")");
        System.out.println("Відсортована мапа слів: " + FrequencyCounter.toSortedMap(words));

        FrequencyCounter<Character> chars = new FrequencyCounter<>();
        for (char c : "abracadabra".toCharArray()) {
            chars.record(c);
        }
        System.out.println("Відсортована мапа символів: " + FrequencyCounter.toSortedMap(chars));
    }
}
