package semester1.practice14;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Task32ContainsValueVsBinarySearch {
    public static void main(String[] args) {
        int mapSize = 50_000;
        Map<Integer, String> map = new HashMap<>(mapSize * 2);
        for (int i = 0; i < mapSize; i++) {
            map.put(i, "VAL-" + i);
        }

        int queries = 1_000;
        long startKey = System.nanoTime();
        for (int q = 0; q < queries; q++) {
            map.containsKey(mapSize - 1 - q);
        }
        long timeKey = System.nanoTime() - startKey;

        long startVal = System.nanoTime();
        for (int q = 0; q < queries; q++) {
            map.containsValue("NON-EXISTENT-" + q);
        }
        long timeVal = System.nanoTime() - startVal;

        System.out.printf("1000 containsKey O(1): %.3f мс; 1000 containsValue O(n): %.2f мс%n",
                timeKey / 1_000_000.0, timeVal / 1_000_000.0);

        int arrSize = 1_000_000;
        int[] sorted = new int[arrSize];
        for (int i = 0; i < arrSize; i++) {
            sorted[i] = i * 2;
        }
        int target = sorted[arrSize - 1];

        int linearSteps = 0;
        for (int v : sorted) {
            linearSteps++;
            if (v == target) {
                break;
            }
        }

        int binarySteps = 0;
        int low = 0;
        int high = sorted.length - 1;
        while (low <= high) {
            binarySteps++;
            int mid = low + (high - low) / 2;
            if (sorted[mid] == target) {
                break;
            } else if (sorted[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        int idx = Arrays.binarySearch(sorted, target);
        System.out.println("Лінійний пошук O(n) кроків: " + linearSteps
                + ", бінарний пошук O(log n) кроків: " + binarySteps + ", індекс: " + idx);
    }
}
