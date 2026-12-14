package semester1.practice08.homework;

public class Task3Vector3DHierarchy {
    public static void main(String[] args) {
        // 1. Рівень 1 (2D)
        Vector2D v2d = new Vector2D(3.0, 4.0);
        System.out.println("1. Рівень 1 (2D): " + v2d);

        // 2. Рівень 2 (3D)
        Vector3D v3d = new Vector3D(3.0, 4.0, 12.0);
        Vector3D displacement = new Vector3D(2.0, 0.0, 5.0);
        System.out.println("2. Рівень 2 (3D): " + v3d);
        System.out.println("   Вектор переміщення S: " + displacement);

        // 3. Рівень 3 (Фізична сила)
        ForceVector3D force = new ForceVector3D("Тяга ракети", 3.0, 4.0, 12.0);
        double work = force.calculateWork(displacement);
        double acceleration = force.calculateAcceleration(2.5);

        System.out.println("\n3. Рівень 3 (Фізична сила):");
        System.out.println("   " + force);
        System.out.printf("   -> Виконана механічна робота A = F · S = %.2f Дж\n", work);
        System.out.printf("   -> Прискорення тіла масою 2.5 кг: a = %.2f м/с²\n", acceleration);

        System.out.println("=======================================================================");
    }
}
