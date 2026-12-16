package semester1.practice13;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Task30FinalSummary {
    public static void runFinalSummary() {
        HashMap<String, Product> catalog = new HashMap<>();
        catalog.put("P-1", new Product("P-1", "Кава", 120.0));
        catalog.put("P-2", new Product("P-2", "Чай", 0.0));
        catalog.put("P-3", new Product("P-3", "Печиво", 85.0));

        HashMap<String, Integer> ordersCount = new HashMap<>();
        ordersCount.put("P-1", ordersCount.getOrDefault("P-1", 0) + 1);
        ordersCount.put("P-2", ordersCount.getOrDefault("P-2", 0) + 1);
        ordersCount.put("P-1", ordersCount.getOrDefault("P-1", 0) + 1);

        var it = catalog.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Product> entry = it.next();
            if (entry.getValue().getPrice() <= 0.0) {
                it.remove();
            }
        }

        HashMap<String, Shape> shapes = new HashMap<>();
        shapes.put("S-1", new Circle("S-1", 2.0));
        shapes.put("S-2", new Rectangle("S-2", 3.0, 4.0));

        double totalShapeArea = 0.0;
        for (Shape s : shapes.values()) {
            totalShapeArea += s.getArea();
        }

        HashMap<String, Product> catalogCopy = new HashMap<>(catalog);
        System.out.println("Каталог (копія): " + catalogCopy);
        System.out.println("Лічильник замовлень: " + ordersCount);
        System.out.println("Сумарна площа фігур: " + String.format("%.2f", totalShapeArea));
    }

    public static void main(String[] args) {
        runFinalSummary();
    }
}
