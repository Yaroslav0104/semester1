package semester1.practice06.homework;

public class Task3Vector2D {
    public static void main(String[] args) {
        System.out.println("=== ВЕКТОРНИЙ АНАЛІЗАТОР (2D GEOMETRY) ===");

        Vector2D vectorA = new Vector2D();
        vectorA.set(3.0, 4.0);
        System.out.printf("Вектор A: (%.2f; %.2f), Довжина |A| = %.2f\n",
                vectorA.getX(), vectorA.getY(), vectorA.getLength());

        Vector2D vectorB = new Vector2D();
        vectorB.set(-4.0, 3.0);
        System.out.printf("Вектор B: (%.2f; %.2f), Довжина |B| = %.2f\n\n",
                vectorB.getX(), vectorB.getY(), vectorB.getLength());

        double dot = vectorA.dotProduct(vectorB.getX(), vectorB.getY());
        boolean isPerpendicular = vectorA.isPerpendicularTo(vectorB.getX(), vectorB.getY());

        System.out.printf("Скалярний добуток A · B: %.2f\n", dot);
        System.out.println("Чи є вектори перпендикулярними (кут 90°)? -> " + (isPerpendicular ? "ТАК (true)" : "НІ (false)"));

        System.out.println("\nНормалізація вектора A...");
        vectorA.normalize();
        System.out.printf("Одиничний вектор A: (%.2f; %.2f)\n", vectorA.getX(), vectorA.getY());
        System.out.printf("Нова довжина вектора A: %.2f\n", vectorA.getLength());
        System.out.println("==========================================");
    }
}
