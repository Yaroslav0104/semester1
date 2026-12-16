package semester1.practice14;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Task26ListContainsVsHashMapGet {
    // ArrayList.contains() виконує лінійний пошук за O(n), тому 10 000 запитів дають ~O(m * n).
    // HashMap.containsKey() обчислює хеш і звертається до бакета за O(1), даючи ~O(m).
    public static void main(String[] args) {
        int size = 50_000;
        List<Integer> list = new ArrayList<>(size);
        Map<Integer, Boolean> map = new HashMap<>(size * 2);

        for (int i = 0; i < size; i++) {
            list.add(i);
            map.put(i, Boolean.TRUE);
        }

        int queries = 10_000;
        int foundList = 0;
        long startList = System.nanoTime();
        for (int q = 0; q < queries; q++) {
            int target = (q % 2 == 0) ? (25_000 + q) : (size + q);
            if (list.contains(target)) {
                foundList++;
            }
        }
        long timeList = System.nanoTime() - startList;

        int foundMap = 0;
        long startMap = System.nanoTime();
        for (int q = 0; q < queries; q++) {
            int target = (q % 2 == 0) ? (25_000 + q) : (size + q);
            if (map.containsKey(target)) {
                foundMap++;
            }
        }
        long timeMap = System.nanoTime() - startMap;

        double msList = timeList / 1_000_000.0;
        double msMap = timeMap / 1_000_000.0;
        System.out.printf("ArrayList.contains: %.2f мс (знайдено %d)%n", msList, foundList);
        System.out.printf("HashMap.containsKey: %.2f мс (знайдено %d)%n", msMap, foundMap);
        System.out.printf("Прискорення: у ~%.1f раза%n", msList / Math.max(msMap, 0.001));
    }
}
