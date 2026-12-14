package semester1.practice12.homework;

import java.util.HashSet;
import java.util.List;

public class Task3GeometryCanvasAndStats {
    public static void main(String[] args) {
        GeometryCanvas canvas1 = new GeometryCanvas("Головне полотно");

        List<Shape> candidates = List.of(
                new Circle("C-1", "Red", 3.0),
                new Circle("C-1", "Blue", 5.0),
                new Rectangle("R-1", "Blue", 4.0, 5.0),
                new Rectangle("R-2", "Green", 2.0, 3.0),
                new RightTriangle("T-1", "Red", 3.0, 4.0),
                new RightTriangle("T-2", "Yellow", 6.0, 8.0)
        );

        System.out.println("================  ГЕОМЕТРИЧНЕ ПОЛОТНО: ООП + КОЛЕКЦІЇ  ================");
        System.out.println("Додавання фігур на '" + canvas1.getTitle() + "':");
        for (Shape s : candidates) {
            if (canvas1.addShape(s)) {
                System.out.println("Додано: " + s);
            } else {
                System.out.println("Відхилено (дублікат ID): " + s.getId());
            }
        }

        HashSet<String> colors1Before = canvas1.getUniqueColors();
        System.out.println("\n[ДО ОЧИЩЕННЯ]");
        System.out.println("  Фігур на полотні: " + canvas1.getShapesCopy().size()
                + " | Сумарна площа: " + String.format("%.2f", canvas1.getTotalArea())
                + " | Сумарний периметр: " + String.format("%.2f", canvas1.getTotalPerimeter()));
        System.out.println("  Унікальні кольори [" + colors1Before.size() + "]: " + colors1Before);

        System.out.println("\n>>> Видалення фігур із площею < 10.0 через Iterator.remove()...");
        canvas1.removeSmallShapes(10.0);

        HashSet<String> c1 = canvas1.getUniqueColors();
        System.out.println("\n[ПІСЛЯ ОЧИЩЕННЯ]");
        System.out.println("  Фігур на полотні: " + canvas1.getShapesCopy().size()
                + " | Сумарна площа: " + String.format("%.2f", canvas1.getTotalArea())
                + " | Сумарний периметр: " + String.format("%.2f", canvas1.getTotalPerimeter()));
        System.out.println("  Унікальні кольори [" + c1.size() + "]: " + c1);

        HashSet<String> palette2 = new HashSet<>(List.of("Blue", "Yellow", "Purple"));
        HashSet<String> commonColors = new HashSet<>(c1);
        commonColors.retainAll(palette2);

        HashSet<String> onlyFirstColors = new HashSet<>(c1);
        onlyFirstColors.removeAll(palette2);

        HashSet<String> allColors = new HashSet<>(c1);
        allColors.addAll(palette2);

        System.out.println("\n--- Порівняння палітр (HashSet) ---");
        System.out.println("  Палітра полотна 2 [" + palette2.size() + "]:       " + palette2);
        System.out.println("  Спільні кольори (C1 ∩ C2):   " + commonColors);
        System.out.println("  Тільки на полотні 1 (C1 \\ C2): " + onlyFirstColors);
        System.out.println("  Усі кольори разом (C1 U C2): " + allColors);
        System.out.println("============================================================================");
    }
}
