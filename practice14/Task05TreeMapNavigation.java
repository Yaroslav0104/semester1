package semester1.practice14;

import java.util.NavigableMap;
import java.util.TreeMap;

public class Task05TreeMapNavigation {
    public static void main(String[] args) {
        NavigableMap<Integer, String> timeline = new TreeMap<>();
        timeline.put(1995, "Java 1.0");
        timeline.put(2004, "Java 5 (Generics)");
        timeline.put(2014, "Java 8 (Lambdas)");
        timeline.put(2018, "Java 11 LTS");
        timeline.put(2021, "Java 17 LTS");
        timeline.put(2023, "Java 21 LTS");

        System.out.println("Перший ключ: " + timeline.firstKey() + " -> " + timeline.get(timeline.firstKey()));
        System.out.println("Останній ключ: " + timeline.lastKey() + " -> " + timeline.get(timeline.lastKey()));
        System.out.println("floorKey(2015): " + timeline.floorKey(2015));
        System.out.println("ceilingKey(2015): " + timeline.ceilingKey(2015));
        System.out.println("subMap(2004..2021): " + timeline.subMap(2004, true, 2021, true));
    }
}
