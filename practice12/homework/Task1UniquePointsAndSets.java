package semester1.practice12.homework;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class Task1UniquePointsAndSets {
    public static void main(String[] args) {
        List<Point2D> rawA = new ArrayList<>(List.of(
                new Point2D(0, 0),
                new Point2D(3, 4),
                new Point2D(1, 2),
                new Point2D(3, 4),
                new Point2D(6, 8),
                new Point2D(5, 0),
                new Point2D(1, 2)
        ));

        List<Point2D> rawB = new ArrayList<>(List.of(
                new Point2D(3, 4),
                new Point2D(5, 0),
                new Point2D(2, 2),
                new Point2D(8, 6),
                new Point2D(2, 2),
                new Point2D(0, 10)
        ));

        HashSet<Point2D> setA = new HashSet<>(rawA);
        HashSet<Point2D> setB = new HashSet<>(rawB);

        System.out.println("================  ГЕОДЕЗИЧНИЙ РАДАР: HASHSET ТА ITERATOR ================");
        System.out.println("Сенсор A: отримано " + rawA.size() + " точок -> унікальних (HashSet): " + setA.size() + " " + setA);
        System.out.println("Сенсор B: отримано " + rawB.size() + " точок -> унікальних (HashSet): " + setB.size() + " " + setB);

        HashSet<Point2D> unionSet = PointSetUtils.union(setA, setB);
        HashSet<Point2D> intersectionSet = PointSetUtils.intersection(setA, setB);
        HashSet<Point2D> differenceSet = PointSetUtils.difference(setA, setB);

        System.out.println("\n--- Операції над множинами (HashSet) ---");
        System.out.println("Об'єднання (A U B) [" + unionSet.size() + "]:  " + unionSet);
        System.out.println("Перетин (A ∩ B) [" + intersectionSet.size() + "]:     " + intersectionSet);
        System.out.println("Різниця (A \\ B) [" + differenceSet.size() + "]:     " + differenceSet);

        System.out.println("\n--- Фільтрація через Iterator (R_max = 7.0) ---");
        int removed = PointSetUtils.removeFarPoints(unionSet, 7.0);
        System.out.println("Видалено точок поза радіусом: " + removed);
        System.out.println("Залишилось у зоні [" + unionSet.size() + "]:   " + unionSet);
        System.out.println("==============================================================================");
    }
}
