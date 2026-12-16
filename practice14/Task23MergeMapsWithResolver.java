package semester1.practice14;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.BinaryOperator;

public class Task23MergeMapsWithResolver {
    public static <K, V> Map<K, V> mergeMaps(Map<K, V> first, Map<K, V> second, BinaryOperator<V> resolver) {
        Map<K, V> result = new LinkedHashMap<>(first);
        for (Map.Entry<K, V> entry : second.entrySet()) {
            result.merge(entry.getKey(), entry.getValue(), resolver);
        }
        return result;
    }

    public static void main(String[] args) {
        Map<String, Integer> m1 = new HashMap<>();
        m1.put("x", 10);
        m1.put("y", 20);

        Map<String, Integer> m2 = new HashMap<>();
        m2.put("y", 15);
        m2.put("z", 30);

        System.out.println("Злиття Integer (сума): " + mergeMaps(m1, m2, Integer::sum));

        Map<String, String> s1 = new HashMap<>();
        s1.put("roles", "USER");
        s1.put("env", "dev");

        Map<String, String> s2 = new HashMap<>();
        s2.put("roles", "ADMIN");

        System.out.println("Злиття String (об'єднання): " + mergeMaps(s1, s2, (a, b) -> a + ", " + b));
    }
}
