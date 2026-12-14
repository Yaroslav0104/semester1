package semester1.practice12.homework;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

public class GeometryCanvas {
    private final String title;
    private final ArrayList<Shape> shapes = new ArrayList<>();
    private final HashSet<String> usedIds = new HashSet<>();

    public GeometryCanvas(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public boolean addShape(Shape s) {
        if (s == null || !usedIds.add(s.getId())) {
            return false;
        }
        shapes.add(s);
        return true;
    }

    public int removeSmallShapes(double minArea) {
        int removed = 0;
        Iterator<Shape> it = shapes.iterator();
        while (it.hasNext()) {
            Shape s = it.next();
            if (s.getArea() < minArea) {
                System.out.println("  🗑️ Видалено: " + s.getId() + " (площа " + String.format("%.2f", s.getArea()) + ")");
                usedIds.remove(s.getId());
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    public double getTotalArea() {
        double sum = 0.0;
        for (Shape s : shapes) {
            sum += s.getArea();
        }
        return sum;
    }

    public double getTotalPerimeter() {
        double sum = 0.0;
        for (Shape s : shapes) {
            sum += s.getPerimeter();
        }
        return sum;
    }

    public HashSet<String> getUniqueColors() {
        HashSet<String> colors = new HashSet<>();
        for (Shape s : shapes) {
            colors.add(s.getColor());
        }
        return colors;
    }

    public ArrayList<Shape> getShapesCopy() {
        return new ArrayList<>(shapes);
    }
}
