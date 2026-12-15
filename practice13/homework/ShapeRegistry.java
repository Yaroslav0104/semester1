package semester1.practice13.homework;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class ShapeRegistry {
    private final HashMap<String, Shape> shapesById = new HashMap<>();

    public boolean addShape(Shape s) {
        if (s == null || shapesById.containsKey(s.getId())) {
            return false;
        }
        shapesById.put(s.getId(), s);
        return true;
    }

    public Shape findById(String id) {
        return shapesById.get(id);
    }

    public int removeSmallShapes(double minArea) {
        int removed = 0;
        var it = shapesById.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Shape> entry = it.next();
            if (entry.getValue().getArea() < minArea) {
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    public double getTotalArea() {
        double total = 0.0;
        for (Shape s : shapesById.values()) {
            total += s.getArea();
        }
        return total;
    }

    public HashMap<String, Double> getAreaByType() {
        HashMap<String, Double> result = new HashMap<>();
        for (Shape s : shapesById.values()) {
            String type = s.getType();
            result.put(type, result.getOrDefault(type, 0.0) + s.getArea());
        }
        return result;
    }

    public HashMap<String, Integer> countByColor() {
        HashMap<String, Integer> result = new HashMap<>();
        for (Shape s : shapesById.values()) {
            String color = s.getColor();
            result.put(color, result.getOrDefault(color, 0) + 1);
        }
        return result;
    }

    public HashMap<String, Shape> getShapesCopy() {
        return new HashMap<>(shapesById);
    }
}
