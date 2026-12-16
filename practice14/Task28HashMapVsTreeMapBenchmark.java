package semester1.practice14;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class Task28HashMapVsTreeMapBenchmark {
    // HashMap має середню складність O(1) завдяки хешуванню та прямій адресації бакетів.
    // TreeMap виконує операції за O(log n) через балансування червоно-чорного дерева, але
    // підтримує відсортовані ключі та діапазонні запити за O(log n) без повного сортування O(n log n).
    public static void main(String[] args) {
        int n = 100_000;
        Map<Integer, Integer> hashMap = new HashMap<>();
        Map<Integer, Integer> treeMap = new TreeMap<>();

        long hmStart = System.nanoTime();
        for (int i = 0; i < n; i++) {
            hashMap.put(i, i * 2);
        }
        for (int i = 0; i < n; i++) {
            hashMap.get(i);
        }
        long hmTime = System.nanoTime() - hmStart;

        long tmStart = System.nanoTime();
        for (int i = 0; i < n; i++) {
            treeMap.put(i, i * 2);
        }
        for (int i = 0; i < n; i++) {
            treeMap.get(i);
        }
        long tmTime = System.nanoTime() - tmStart;

        System.out.printf("HashMap (100k put + 100k get): %.2f мс%n", hmTime / 1_000_000.0);
        System.out.printf("TreeMap (100k put + 100k get): %.2f мс%n", tmTime / 1_000_000.0);
    }
}
