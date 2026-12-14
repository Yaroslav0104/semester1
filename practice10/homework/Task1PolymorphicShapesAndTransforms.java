package semester1.practice10.homework;

public class Task1PolymorphicShapesAndTransforms {
    public static void main(String[] args) {
        AbstractShape2D[] shapes = {
                new CircleShape("Коло-Лінза", 0.0, 0.0, 5.0),
                new RectangleShape("Рамка-А", 2.0, 3.0, 4.0, 6.0),
                new ImmutableReferenceSquare("Еталон-Квадрат", 10.0, 10.0, 5.0)
        };

        System.out.println("[СТАН СЦЕНИ ДО ТРАНСФОРМАЦІЇ]:");
        printShapes(shapes);
        System.out.printf("Сумарна площа сцени: %.2f кв.од.%n", calculateTotalArea(shapes));

        System.out.println("\n-> Виконуємо пакетну трансформацію (scale x2.0, rotate +45.0°) через instanceof...");
        transformScene(shapes, 2.0, 45.0);

        System.out.println("\n[СТАН СЦЕНИ ПІСЛЯ ТРАНСФОРМАЦІЇ]:");
        printShapes(shapes);
        System.out.printf("Нова сумарна площа сцени: %.2f кв.од.%n", calculateTotalArea(shapes));
        System.out.println("==================================================================================");
    }

    public static double calculateTotalArea(AbstractShape2D[] shapes) {
        if (shapes == null) return 0.0;
        double total = 0.0;
        for (AbstractShape2D shape : shapes) {
            if (shape != null) {
                total += shape.getArea();
            }
        }
        return total;
    }

    public static void transformScene(AbstractShape2D[] shapes, double scaleFactor, double rotateDeg) {
        if (shapes == null) return;
        for (AbstractShape2D shape : shapes) {
            if (shape == null) continue;

            boolean transformed = false;
            if (shape instanceof Scalable2D scalable) {
                scalable.scale(scaleFactor);
                System.out.printf("   [Scalable2D] '%s' масштабовано в %.1f разів%n", shape.getName(), scaleFactor);
                transformed = true;
            }
            if (shape instanceof Rotatable2D rotatable) {
                rotatable.rotate(rotateDeg);
                System.out.printf("   [Rotatable2D] '%s' повернуто на %+.1f° (поточний кут: %.1f°)%n",
                        shape.getName(), rotateDeg, rotatable.getRotationAngle());
                transformed = true;
            }
            if (!transformed) {
                System.out.printf("   [Info] '%s' (%s) пропущено — не підтримує трансформації.%n",
                        shape.getName(), shape.getClass().getSimpleName());
            }
        }
    }

    private static void printShapes(AbstractShape2D[] shapes) {
        for (int i = 0; i < shapes.length; i++) {
            System.out.printf("  %d. %s%n", i + 1, shapes[i]);
        }
    }
}
