package semester1.practice13;

import java.util.HashMap;
import java.util.Map;

public class Task17MergeWarehouses {
    public static HashMap<String, Integer> mergeStocks(HashMap<String, Integer> a, HashMap<String, Integer> b) {
        HashMap<String, Integer> merged = new HashMap<>(a);
        for (Map.Entry<String, Integer> entry : b.entrySet()) {
            String item = entry.getKey();
            merged.put(item, merged.getOrDefault(item, 0) + entry.getValue());
        }
        return merged;
    }

    public static void main(String[] args) {
        HashMap<String, Integer> warehouseA = new HashMap<>();
        warehouseA.put("Яблука", 30);
        warehouseA.put("Банани", 20);
        warehouseA.put("Апельсини", 15);

        HashMap<String, Integer> warehouseB = new HashMap<>();
        warehouseB.put("Банани", 25);
        warehouseB.put("Груші", 40);
        warehouseB.put("Яблука", 10);

        HashMap<String, Integer> result = mergeStocks(warehouseA, warehouseB);
        System.out.println("Об'єднаний склад: " + result);
        System.out.println("Склад А без змін: " + warehouseA);
        System.out.println("Склад Б без змін: " + warehouseB);
    }
}
