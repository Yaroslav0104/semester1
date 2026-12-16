package semester1.practice14;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Predicate;

public class Task24GenericFilterMap {
    public static <K, V> Map<K, V> filterMap(Map<K, V> source, Predicate <Map.Entry<K, V>> condition) {
        Map<K, V> filtered = new LinkedHashMap<>();
        for (Map.Entry<K, V> entry : source.entrySet()) {
            if (condition.test(entry)) {
                filtered.put(entry.getKey(), entry.getValue());
            }
        }
        return filtered;
    }

    public static void main(String[] args) {
        Map<String, Double> prices = new LinkedHashMap<>();
        prices.put("Книга", 320.0);
        prices.put("Смартфон", 14500.0);
        prices.put("Навушники", 1800.0);
        prices.put("Блокнот", 150.0);

        Map<String, Double> expensive = filterMap(prices, e -> e.getValue() > 500.0);
        System.out.println("Дорожчі за 500.0: " + expensive);
        System.out.println("Вихідна мапа без змін: " + prices);

        Map<Integer, String> labels = new LinkedHashMap<>();
        labels.put(1, "One");
        labels.put(2, "Two");
        labels.put(3, "Three");
        labels.put(4, "Four");

        Map<Integer, String> evenKeys = filterMap(labels, e -> e.getKey() % 2 == 0);
        System.out.println("Парні ключі: " + evenKeys);
    }
}
