package semester1.practice14;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Task18InvertMapGenerics {
    public static <K, V> Map<V, List<K>> invertMap(Map<K, V> source) {
        Map<V, List<K>> inverted = new LinkedHashMap<>();
        for (Map.Entry<K, V> entry : source.entrySet()) {
            inverted.computeIfAbsent(entry.getValue(), k -> new ArrayList<>()).add(entry.getKey());
        }
        return inverted;
    }

    public static void main(String[] args) {
        Map<String, String> studentToGroup = new LinkedHashMap<>();
        studentToGroup.put("Анна", "ІПЗ-11");
        studentToGroup.put("Богдан", "ІПЗ-12");
        studentToGroup.put("Віра", "ІПЗ-11");
        studentToGroup.put("Денис", "ІПЗ-12");

        Map<String, List<String>> groupToStudents = invertMap(studentToGroup);
        System.out.println("Інвертована мапа: " + groupToStudents);
    }
}
