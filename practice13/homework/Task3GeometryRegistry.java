package semester1.practice13.homework;

import java.util.HashMap;
import java.util.Map;

public class Task3GeometryRegistry {
    public static void main(String[] args) {
        ShapeRegistry registry = new ShapeRegistry();

        System.out.println("================ РЕЄСТР ГЕОМЕТРИЧНИХ ФІГУР ================");

        Shape[] inputs = {
                new Circle("C-1", "Синій", 3.0),
                new Circle("C-2", "Червоний", 1.5),
                new Rectangle("R-1", "Синій", 5.0, 4.0),
                new Rectangle("R-2", "Зелений", 2.0, 3.0),
                new Rectangle("R-3", "Червоний", 6.0, 3.0),
                new Circle("C-1", "Жовтий", 10.0)
        };

        for (Shape s : inputs) {
            if (!registry.addShape(s)) {
                System.out.println("  ⚠️ Відхилено дублікат ID: " + s.getId() + " вже існує в реєстрі!");
            }
        }

        System.out.println("  До очищення: " + registry.getShapesCopy().size() + " фігур | Загальна площа: " + String.format("%.2f", registry.getTotalArea()));
        System.out.println("  Пошук за ID \"R-1\": " + registry.findById("R-1"));

        System.out.println("\n--- Очищення малих фігур (площа < 10.0) через Iterator ---");
        int removed = registry.removeSmallShapes(10.0);
        System.out.println("  🗑️ Видалено фігур: " + removed);
        System.out.println("  Залишилось фігур: " + registry.getShapesCopy().size() + " | Загальна площа: " + String.format("%.2f", registry.getTotalArea()));

        HashMap<String, Double> areaByType = registry.getAreaByType();
        HashMap<String, Integer> countByColor = registry.countByColor();

        StringBuilder areaFormatted = new StringBuilder("{");
        int i = 0;
        for (Map.Entry<String, Double> e : areaByType.entrySet()) {
            if (i++ > 0) areaFormatted.append(", ");
            areaFormatted.append(e.getKey()).append("=").append(String.format("%.2f", e.getValue()));
        }
        areaFormatted.append("}");

        System.out.println("\n--- Зведена аналітика (HashMap) ---");
        System.out.println("  Площа за типом:   " + areaFormatted);
        System.out.println("  Кількість кольорів: " + countByColor);
        System.out.println("==============================================================");
    }
}
