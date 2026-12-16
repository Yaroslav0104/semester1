package semester1.practice13;

import java.util.HashMap;
import java.util.Map;

public class Task18OrderFulfillment {
    public static boolean canFulfillOrder(HashMap<String, Integer> warehouse, HashMap<String, Integer> order) {
        for (Map.Entry<String, Integer> entry : order.entrySet()) {
            int available = warehouse.getOrDefault(entry.getKey(), 0);
            if (available < entry.getValue()) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        HashMap<String, Integer> warehouse = new HashMap<>();
        warehouse.put("Зошит", 10);
        warehouse.put("Ручка", 25);
        warehouse.put("Олівець", 5);

        HashMap<String, Integer> order = new HashMap<>();
        order.put("Зошит", 4);
        order.put("Олівець", 8);
        order.put("Лінійка", 2);

        if (canFulfillOrder(warehouse, order)) {
            for (Map.Entry<String, Integer> entry : order.entrySet()) {
                String item = entry.getKey();
                warehouse.put(item, warehouse.get(item) - entry.getValue());
            }
            System.out.println("Замовлення виконано. Залишки: " + warehouse);
        } else {
            System.out.println("Недостатньо товарів для замовлення:");
            for (Map.Entry<String, Integer> entry : order.entrySet()) {
                int have = warehouse.getOrDefault(entry.getKey(), 0);
                int need = entry.getValue();
                if (have < need) {
                    System.out.println("  " + entry.getKey() + ": потрібно " + need + ", є " + have);
                }
            }
        }
    }
}
