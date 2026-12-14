package semester1.practice08.homework;

public class Task1GeometryInheritance {
    public static void main(String[] args) {
        System.out.println("Базове коло:");
        Circle baseCircle = new Circle(5.0);
        System.out.println(baseCircle);

        System.out.println("\nЦиліндр (успадковано від Circle):");
        Cylinder cylinder = new Cylinder(5.0, 10.0);
        System.out.println(cylinder);

        System.out.println("\nКонус (успадковано від Circle):");
        Cone cone = new Cone(3.0, 4.0);
        System.out.println(cone);

        System.out.println("=========================================================");
    }
}
