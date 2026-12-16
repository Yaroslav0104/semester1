package semester1.practice14;

import java.time.DayOfWeek;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Task22WildcardsPecsMap {
    public static void printNumericMap(Map<?, ? extends Number> map) {
        for (Map.Entry<?, ? extends Number> entry : map.entrySet()) {
            System.out.println("  " + entry.getKey() + " => " + entry.getValue());
        }
    }

    public static <K, V> void copyEntries(Map<? extends K, ? extends V> source, Map<? super K, ? super V> target) {
        for (Map.Entry<? extends K, ? extends V> entry : source.entrySet()) {
            target.put(entry.getKey(), entry.getValue());
        }
    }

    public static void main(String[] args) {
        Map<String, Integer> intMap = new HashMap<>();
        intMap.put("a", 10);
        intMap.put("b", 20);

        Map<Integer, Double> doubleMap = new HashMap<>();
        doubleMap.put(1, 3.5);

        Map<DayOfWeek, Long> dayMap = new HashMap<>();
        dayMap.put(DayOfWeek.MONDAY, 100L);

        System.out.println("Числові мапи:");
        printNumericMap(intMap);
        printNumericMap(doubleMap);
        printNumericMap(dayMap);

        Map<Object, Number> target = new LinkedHashMap<>();
        copyEntries(intMap, target);
        System.out.println("Скопійовано у Map<Object, Number>: " + target);
    }
}
