package semester1.practice14;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class Task19ComparableKeyGenerics {
    public static <K extends Comparable<K>, V> TreeMap<K, V> sortByKey(Map<K, V> input) {
        return new TreeMap<>(input);
    }

    public static <K extends Comparable<K>, V> K findMaxKey(Map<K, V> map) {
        K maxKey = null;
        for (K key : map.keySet()) {
            if (maxKey == null || key.compareTo(maxKey) > 0) {
                maxKey = key;
            }
        }
        return maxKey;
    }

    public static void main(String[] args) {
        Map<String, Integer> wordScores = new HashMap<>();
        wordScores.put("zebra", 10);
        wordScores.put("apple", 25);
        wordScores.put("mango", 15);

        System.out.println("Відсортовано за ключем (String): " + sortByKey(wordScores));
        System.out.println("Максимальний ключ (String): " + findMaxKey(wordScores));

        Map<Integer, String> events = new HashMap<>();
        events.put(300, "Event C");
        events.put(100, "Event A");
        events.put(200, "Event B");

        System.out.println("Відсортовано за ключем (Integer): " + sortByKey(events));
        System.out.println("Максимальний ключ (Integer): " + findMaxKey(events));
    }
}
