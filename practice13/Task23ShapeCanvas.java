package semester1.practice13;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

abstract class Shape {
    private String id;

    protected Shape(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public abstract double getArea();

    @Override
    public String toString() {
        return id + " (area=" + String.format("%.2f", getArea()) + ")";
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(String id, double radius) {
        super(id);
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {
    private double width;
    private double height;

    public Rectangle(String id, double width, double height) {
        super(id);
        this.width = width;
        this.height = height;
    }

    @Override
    public double getArea() {
        return width * height;
    }
}

public class Task23ShapeCanvas {
    public static void main(String[] args) {
        HashMap<String, Shape> canvas = new HashMap<>();
        canvas.put("C-1", new Circle("C-1", 3.0));
        canvas.put("C-2", new Circle("C-2", 1.0));
        canvas.put("R-1", new Rectangle("R-1", 4.0, 5.0));
        canvas.put("R-2", new Rectangle("R-2", 2.0, 3.0));

        System.out.println("Фігура C-1: " + canvas.get("C-1"));

        double totalArea = 0.0;
        for (Shape s : canvas.values()) {
            totalArea += s.getArea();
        }
        System.out.println("Сумарна площа: " + String.format("%.2f", totalArea));

        var it = canvas.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Shape> entry = it.next();
            if (entry.getValue().getArea() < 15.0) {
                it.remove();
            }
        }

        System.out.println("Фігури з площею >= 15.0: " + canvas);
    }
}
