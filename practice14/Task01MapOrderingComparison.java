package semester1.practice14;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class Task01MapOrderingComparison {
    // HashMap не гарантує порядок ключів (залежить від hashCode і бакетів),
    // LinkedHashMap зберігає порядок додавання,
    // TreeMap автоматично сортує ключі за зростанням (природний порядок String / Comparable).
    public static void main(String[] args) {
        String[] cities = {"Київ", "Львів", "Одеса", "Дніпро", "Харків", "Вінниця"};
        int[] populations = {2950, 720, 1010, 980, 1420, 370};

        Map<String, Integer> hashMap = new HashMap<>();
        Map<String, Integer> linkedHashMap = new LinkedHashMap<>();
        Map<String, Integer> treeMap = new TreeMap<>();

        for (int i = 0; i < cities.length; i++) {
            hashMap.put(cities[i], populations[i]);
            linkedHashMap.put(cities[i], populations[i]);
            treeMap.put(cities[i], populations[i]);
        }

        System.out.println("HashMap (хаотичний порядок): " + hashMap);
        System.out.println("LinkedHashMap (порядок вставки): " + linkedHashMap);
        System.out.println("TreeMap (сортування за ключем): " + treeMap);
    }
}
